package cn.edu.zsc.scaffold.module.system.service;

import cn.edu.zsc.scaffold.exception.ConstraintException;
import cn.edu.zsc.scaffold.module.common.domain.EnableState;
import cn.edu.zsc.scaffold.module.system.domain.Dept;
import cn.edu.zsc.scaffold.module.system.domain.Role;
import cn.edu.zsc.scaffold.module.system.dto.RoleDto;
import cn.edu.zsc.scaffold.module.system.repo.RoleRepo;
import cn.edu.zsc.scaffold.module.system.domain.RoleBuilder;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.ActiveProfiles;

import java.util.HashSet;

import static org.apache.commons.lang3.RandomStringUtils.randomAlphabetic;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

/**
 * @author pengzheng
 */
@ActiveProfiles("test")
@SpringBootTest
class RoleServiceTest {

    @Autowired
    private RoleService service;

    @Autowired
    private RoleRepo repo;

    private Role role1;
    private Role role2;

    @BeforeEach
    void setUp() {
        role1 = service.save(RoleBuilder.aRole().type(Role.Type.自定义).name("自定义角色1").build());
        role2 = service.save(RoleBuilder.aRole().type(Role.Type.部门经理).name(Role.Type.部门经理.name()).dataScope(Role.DataScope.部门).deptType(Dept.Type.业务部门).build());
        // 因为roleService是Cache的
        service.init();
    }

    @AfterEach
    void tearDown() {
        repo.deleteAll();
        service.clearCache();
    }

    @Test
    void list() {
        Assertions.assertEquals(2, service.list().size());
    }

    @Test
    void getOne() {
        Assertions.assertEquals(Role.Type.部门经理.name(), service.getOne(Role.Type.部门经理).name);
    }

    @Test
    void create() {
        RoleDto dto = new RoleDto("自定义角色2", Role.DataScope.个人, Dept.Type.业务部门, "remark..", new HashSet<>());
        Role role = service.create(dto);
        assertEquals(dto.name, role.name);
        assertThrows(ConstraintException.class, () -> service.create(dto));
    }

    @Test
    void update() {
        RoleDto dto = new RoleDto(role1.name, role1.dataScope, role1.deptType, randomAlphabetic(5), new HashSet<>());
        Role role = service.update(dto, role1.id);
        Assertions.assertEquals(dto.remark, role.remark);
        dto.name = role2.name;
        assertThrows(ConstraintException.class, () -> service.update(dto, role1.id));
    }

    @Test
    void toggle() {
        EnableState enableState = role1.enableState;
        Role role = service.toggle(role1.id);
        assertEquals(enableState, role.enableState == EnableState.启用 ? EnableState.停用 : EnableState.启用);
    }
}
