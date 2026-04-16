package cn.edu.zsc.scaffold.module.system.service;

import cn.edu.zsc.scaffold.exception.ConstraintException;
import cn.edu.zsc.scaffold.module.common.domain.EnableState;
import cn.edu.zsc.scaffold.module.system.domain.*;
import cn.edu.zsc.scaffold.module.system.req.IdentityReq;
import cn.edu.zsc.scaffold.module.system.req.UserCreateReq;
import cn.edu.zsc.scaffold.module.system.req.UserUpdateReq;
import cn.edu.zsc.scaffold.module.system.query.UserQuery;
import cn.edu.zsc.scaffold.module.system.repo.DeptRepo;
import cn.edu.zsc.scaffold.module.system.repo.RoleRepo;
import cn.edu.zsc.scaffold.module.system.repo.UserRepo;
import com.google.common.collect.Sets;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.test.context.ActiveProfiles;

import javax.annotation.PostConstruct;
import java.util.Set;

import static org.junit.jupiter.api.Assertions.*;

/**
 * @author pengzheng
 */
@ActiveProfiles("test")
@SpringBootTest
class UserServiceTest {

    @Autowired
    private UserService service;

    @Autowired
    private DeptRepo deptRepo;
    @Autowired
    private RoleRepo roleRepo;
    @Autowired
    private UserRepo userRepo;
    @Autowired
    private RoleService roleService;
    @Autowired
    private DeptService deptService;
    @Autowired
    private PasswordEncoder passwordEncoder;

    private User user;
    private Identity identity1;
    private Identity identity2;

    @PostConstruct
    public void init() {
        Dept dept1 = deptRepo.save(DeptBuilder.aDept("#", null).type(Dept.Type.总公司).name("总公司").build());
        Role role1 = roleRepo.save(RoleBuilder.aRole().type(Role.Type.系统管理员).dataScope(Role.DataScope.全局).deptType(Dept.Type.总公司).name(Role.Type.系统管理员.name()).build());
        identity1 = new Identity(dept1, role1);
        Dept dept2 = deptRepo.save(DeptBuilder.aDept("#01", "#").type(Dept.Type.分公司).name("分公司1").build());
        Role role2 = roleRepo.save(RoleBuilder.aRole().type(Role.Type.部门经理).dataScope(Role.DataScope.部门).deptType(Dept.Type.分公司).name(Role.Type.部门经理.name()).build());
        identity2 = new Identity(dept2, role2);
        user = userRepo.save(UserBuilder.anUser(identity1, Sets.newHashSet(identity1, identity2)).username("001").email("pengzheng@zsc.edu.cn").phone("13415366921").password(passwordEncoder.encode("admin")).build());
        roleService.init();
        deptService.init();
        service.init();
    }

    @BeforeEach
    void setUp() {
        if (!userRepo.existsByPhone("13415366921")) {
            init();
        }
    }

    @AfterEach
    void tearDown() {
        userRepo.deleteAll();
        deptRepo.deleteAll();
        roleRepo.deleteAll();
        roleService.clearCache();
        deptService.clearCache();
        service.clearCache();
    }

    @Test
    void page() {
        UserQuery query = new UserQuery();
        assertEquals(1, service.page(query, null).getContent().size());
        query.roleIds = Sets.newHashSet(identity1.role.id);
        assertEquals(1, service.page(query, null).getContent().size());
        query.username = "002";
        assertEquals(0, service.page(query, null).getContent().size());
    }

    @Test
    void create() {
        Set<IdentityReq> identityReqSet = Sets.newHashSet(new IdentityReq(identity1.dept.id, identity1.role.id));
        UserCreateReq req = new UserCreateReq("002", "user2", "user2", "13415366922", "13415366922@esri.com", null, identityReqSet, "remark...");
        User create = service.create(req);
        assertEquals(create.username, req.username);
        assertTrue(userRepo.existsById(create.id));
        assertThrows(ConstraintException.class, () -> service.create(req));
    }

    @Test
    void update() {
        Set<IdentityReq> identityReqSet = Sets.newHashSet(new IdentityReq(identity1.dept.id, identity1.role.id), new IdentityReq(identity2.dept.id, identity2.role.id));
        UserUpdateReq req = new UserUpdateReq("002", "user2", "13415366922", "13415366922@esri.com", null, identityReqSet, "remark...");
        User update = service.update(req, user.id);
        assertEquals(update.name, req.name);
    }

    @Test
    void toggle() {
        EnableState enableState = user.enableState;
        user = service.toggle(user.id);
        assertEquals(enableState, user.enableState == EnableState.启用 ? EnableState.停用 : EnableState.启用);
    }

}
