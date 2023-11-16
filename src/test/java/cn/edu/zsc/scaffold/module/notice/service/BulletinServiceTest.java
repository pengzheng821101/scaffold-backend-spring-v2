package cn.edu.zsc.scaffold.module.notice.service;

import cn.edu.zsc.scaffold.BaseServiceTest;
import cn.edu.zsc.scaffold.exception.StateException;
import cn.edu.zsc.scaffold.module.notice.domain.Bulletin;
import cn.edu.zsc.scaffold.module.notice.domain.BulletinBuilder;
import cn.edu.zsc.scaffold.module.notice.dto.BulletinDto;
import cn.edu.zsc.scaffold.module.notice.query.BulletinQuery;
import cn.edu.zsc.scaffold.module.notice.repo.BulletinRepo;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.data.domain.Pageable;
import org.springframework.test.context.ActiveProfiles;

import java.util.EnumSet;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

/**
 * @author pengzheng
 */
@ActiveProfiles("test")
@SpringBootTest
class BulletinServiceTest extends BaseServiceTest {

    @Autowired
    private BulletinService service;
    @Autowired
    private BulletinRepo repo;

    private Bulletin bulletin1;
    private Bulletin bulletin2;
    private Bulletin bulletin3;

    @BeforeEach
    void setUp() {
        bulletin1 = repo.save(BulletinBuilder.aBulletin().state(Bulletin.State.已发布).build());
        bulletin2 = repo.save(BulletinBuilder.aBulletin().state(Bulletin.State.已关闭).build());
        bulletin3 = repo.save(BulletinBuilder.aBulletin().build());
    }

    @AfterEach
    void tearDown() {
        repo.deleteAll();
    }

    @Test
    void detail() {
        Bulletin bulletin = service.detail(bulletin1.id , bulletin1.state);
        Assertions.assertEquals(bulletin.content, bulletin1.content);
    }

    @Test
    void page() {
        BulletinQuery query = new BulletinQuery(bulletin2.title, null, null, null);
        assertEquals(1, service.page(query, Pageable.unpaged()).getContent().size());
        query.title = null;
        query.states = EnumSet.of(Bulletin.State.已发布, Bulletin.State.编辑中);
        assertEquals(2, service.page(query, Pageable.unpaged()).getContent().size());
    }

    @Test
    void create() {
        BulletinDto dto = new BulletinDto("title1", false, "content1", "remark...", null);
        Bulletin bulletin = service.create(userDetails, dto);
        assertEquals(bulletin.getEditUser().id, userDetails.id);
        assertEquals(bulletin.content, dto.content);
        assertEquals(bulletin.state, Bulletin.State.编辑中);
    }

    @Test
    void update() {
        BulletinDto dto = new BulletinDto("title1", false, "content1", "remark...", null);
        Bulletin bulletin = service.update(userDetails, dto, bulletin1.id);
        assertEquals(bulletin.getEditUser().id, userDetails.id);
        assertEquals(bulletin.content, dto.content);
        assertEquals(bulletin.state, Bulletin.State.编辑中);
        assertThrows(StateException.class, () -> service.update(userDetails, dto, bulletin2.id));
    }

    @Test
    void publish() {
        Bulletin bulletin = service.publish(userDetails, bulletin3.id);
        assertEquals(bulletin.state, Bulletin.State.已发布);
        assertEquals(bulletin.publishUser.id, userDetails.id);
        assertThrows(StateException.class, () -> service.publish(userDetails, bulletin1.id));
    }

    @Test
    void close() {
        Bulletin bulletin = service.close(userDetails, bulletin1.id);
        assertEquals(bulletin.state, Bulletin.State.已关闭);
        assertEquals(bulletin.closeUser.id, userDetails.id);
        assertThrows(StateException.class, () -> service.close(userDetails, bulletin3.id));
    }

    @Test
    void delete() {
        Bulletin bulletin = service.delete(bulletin3.id);
        Assertions.assertEquals(bulletin.id, bulletin3.id);
        assertThrows(StateException.class, () -> service.delete(bulletin1.id));
    }
}
