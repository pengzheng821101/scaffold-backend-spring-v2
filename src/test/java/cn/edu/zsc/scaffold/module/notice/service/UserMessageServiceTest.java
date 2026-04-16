package cn.edu.zsc.scaffold.module.notice.service;

import cn.edu.zsc.scaffold.BaseServiceTest;
import cn.edu.zsc.scaffold.framework.security.UserDetailsImpl;
import cn.edu.zsc.scaffold.module.notice.domain.*;
import cn.edu.zsc.scaffold.module.notice.req.MessageSettingReq;
import cn.edu.zsc.scaffold.module.notice.req.UserMessageReq;
import cn.edu.zsc.scaffold.module.notice.query.UserMessageQuery;
import cn.edu.zsc.scaffold.module.notice.repo.MessageRepo;
import cn.edu.zsc.scaffold.module.notice.repo.MessageSettingRepo;
import cn.edu.zsc.scaffold.module.notice.repo.UserMessageRepo;
import cn.hutool.core.date.LocalDateTimeUtil;
import org.assertj.core.util.Sets;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.data.domain.Pageable;
import org.springframework.test.context.ActiveProfiles;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Set;

import static org.junit.jupiter.api.Assertions.*;

/**
 * @author pengzheng
 */
@ActiveProfiles("test")
@SpringBootTest
class UserMessageServiceTest extends BaseServiceTest {

    @Autowired
    private UserMessageService service;
    @Autowired
    private MessageSettingService settingService;
    @Autowired
    private UserMessageRepo repo;
    @Autowired
    private MessageRepo messageRepo;
    @Autowired
    private MessageSettingRepo messageSettingRepo;

    private UserMessage userMessage1;
    private UserMessage userMessage2;

    @BeforeEach
    void setUp() {
        Message message = messageRepo.save(MessageBuilder.aMessage().build());
        userMessage1 = repo.save(new UserMessage(user1, message, false, null));
        userMessage2 = repo.save(new UserMessage(user2, message, true, LocalDateTime.now()));
    }

    @AfterEach
    void tearDown() {
        repo.deleteAll();
        messageRepo.deleteAll();
        messageSettingRepo.deleteAll();
    }

    @Test
    void updateTemplate() {
        MessageSettingReq req = new MessageSettingReq(true, false, "{{ keyName }}", "test");
        MessageSetting setting = settingService.update(req, MessageType.测试);
        Assertions.assertEquals(req.template, setting.template);
    }

    @Test
    void toggleTemplate() {
        boolean disabled = settingService.getOne(MessageType.测试).disabled;
        MessageSetting updated = settingService.toggle(MessageType.测试);
        Assertions.assertNotEquals(disabled, updated.disabled);
    }

    @Test
    void detail() {
        UserMessage.Id id = new UserMessage.Id(userMessage1.user.id, userMessage1.message.id);
        UserMessage userMessage = service.detail(id);
        Assertions.assertEquals(userMessage1.message.content, userMessage.message.content);
    }

    @Test
    void page() {
        UserMessageQuery query = new UserMessageQuery(null, null, null, null, null, null, null, null);
        assertEquals(2, service.page(query, Pageable.unpaged()).getContent().size());
        query.userId = userMessage2.user.id;
        assertEquals(1, service.page(query, Pageable.unpaged()).getContent().size());
    }

    @Test
    void createByAdmin() {
        Set<Long> userIds = Sets.newLinkedHashSet(user1.id, user2.id);
        UserMessageReq req = new UserMessageReq(userIds, MessageType.测试, false, false, false, "test", "test", null);
        List<UserMessage> list = service.createByAdmin(req);
        assertEquals(2, list.size());
        UserMessage userMessage = list.get(0);
        assertEquals(req.title, userMessage.message.title);
        assertFalse(userMessage.message.system);
    }

    @Test
    void createBySystem() {
        MessageSetting setting = settingService.toggle(MessageType.重置密码);
        assertTrue(setting.disabled);
        LocalDateTime now = LocalDateTime.now();
        MessagePayload messagePayload = new MessagePayload.ResetPassword(user1.name, LocalDateTimeUtil.formatNormal(now));
        UserMessage userMessage = service.createBySystem(user1, messagePayload);
        assertNull(userMessage);
        setting = settingService.toggle(MessageType.重置密码);
        assertFalse(setting.disabled);
        MessageSettingReq settingReq = new MessageSettingReq(false, false, "用户{{name}}，您的密码已于{{time}}重置，请使用新密码登陆!", "管理员重置密码");
        setting = settingService.update(settingReq, MessageType.重置密码);
        userMessage = service.createBySystem(user1, messagePayload);
        assertEquals("用户"+user1.name+"，您的密码已于"+ LocalDateTimeUtil.formatNormal(now) + "重置，请使用新密码登陆!", userMessage.message.content);
        assertEquals(setting.email, userMessage.message.email);
        assertEquals(messagePayload.type, userMessage.message.type);
        assertTrue(userMessage.message.system);
    }

    @Test
    void countUnread() {
        assertEquals(1, service.countUnread(userDetails));
        assertEquals(0, service.countUnread(UserDetailsImpl.from(user2)));
    }

    @Test
    void markAsRead() {
        Set<Long> messageIds = Sets.newLinkedHashSet(userMessage1.id.messageId);
        assertEquals(1, service.markAsRead(userDetails, messageIds));
    }

}
