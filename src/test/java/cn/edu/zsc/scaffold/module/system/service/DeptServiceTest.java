package cn.edu.zsc.scaffold.module.system.service;

import cn.edu.zsc.scaffold.exception.ConstraintException;
import cn.edu.zsc.scaffold.module.common.domain.EnableState;
import cn.edu.zsc.scaffold.module.system.domain.Dept;
import cn.edu.zsc.scaffold.module.system.domain.DeptBuilder;
import cn.edu.zsc.scaffold.module.system.dto.DeptCreateDto;
import cn.edu.zsc.scaffold.module.system.dto.DeptUpdateDto;
import cn.edu.zsc.scaffold.module.system.query.DeptQuery;
import cn.edu.zsc.scaffold.module.system.repo.DeptRepo;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.ActiveProfiles;

import static org.apache.commons.lang3.RandomStringUtils.randomAlphabetic;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

/**
 * @author pengzheng
 */
@ActiveProfiles("test")
@SpringBootTest
class DeptServiceTest {

    @Autowired
    private DeptService service;

    @Autowired
    private DeptRepo repo;

    private Dept dept1;
    private Dept dept2;
    private Dept dept3;

    @BeforeEach
    void setUp() {
        dept1 = repo.save(DeptBuilder.aDept("#", null).type(Dept.Type.总公司).name("总公司").build());
        dept2 = repo.save(DeptBuilder.aDept("#01", "#").type(Dept.Type.分公司).name("分公司1").build());
        dept3 = repo.save(DeptBuilder.aDept("#02", "#").type(Dept.Type.分公司).name("分公司2").build());
        service.init();
    }

    @AfterEach
    void tearDown() {
        repo.deleteAll();
        service.clearCache();
    }

    @Test
    void list() {
        assertEquals(3, service.list().size());
        assertEquals(2, service.list(new DeptQuery("#", null, null, null)).size());
        assertEquals(1, service.page(new DeptQuery(null, Dept.Type.分公司, "1", null), null).getContent().size());
    }

    @Test
    void create() {
        DeptCreateDto dto = new DeptCreateDto("#0101", "#01", "业务部门1", Dept.Type.业务部门, null, null, null);
        Dept dept = service.create(dto);
        assertEquals(4, service.list().size());
        Assertions.assertEquals(dept.name, dto.name);
        // 不能创建其他已存在的ID部门
        assertThrows(ConstraintException.class, () -> service.create(dto));
        // 不能创建其他已存在的同级同名部门
        dto.setId("#0102");
        assertThrows(ConstraintException.class, () -> service.create(dto));
    }

    @Test
    void update() {
        DeptUpdateDto dto = new DeptUpdateDto("分公司2", Dept.Type.分公司, randomAlphabetic(5), null, null);
        Dept dept = service.update(dto, dept3.id);
        Assertions.assertEquals(dept.principal, dto.principal);
        // 不能改为其他已存在的同名同代码部门
        dto.name = dept2.name;
        assertThrows(ConstraintException.class, () -> service.update(dto, dept.id));
    }

    @Test
    void toggle() {
        EnableState enableState = dept1.enableState;
        Dept dept = service.toggle(dept1.id);
        assertEquals(enableState, dept.enableState == EnableState.启用 ? EnableState.停用 : EnableState.启用);
    }

}
