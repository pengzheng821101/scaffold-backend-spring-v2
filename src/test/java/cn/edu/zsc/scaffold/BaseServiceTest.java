package cn.edu.zsc.scaffold;

import cn.edu.zsc.scaffold.framework.security.UserDetailsImpl;
import cn.edu.zsc.scaffold.module.system.domain.*;
import cn.edu.zsc.scaffold.module.system.repo.DeptRepo;
import cn.edu.zsc.scaffold.module.system.repo.RoleRepo;
import cn.edu.zsc.scaffold.module.system.repo.UserRepo;
import cn.edu.zsc.scaffold.module.system.service.DeptService;
import cn.edu.zsc.scaffold.module.system.service.RoleService;
import cn.edu.zsc.scaffold.module.system.service.UserService;
import com.google.common.collect.Sets;
import org.junit.jupiter.api.AfterAll;
import org.junit.jupiter.api.BeforeEach;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.test.context.ActiveProfiles;

/**
 * @author pengzheng
 */
@ActiveProfiles("test")
@SpringBootTest
abstract public class BaseServiceTest {

    protected static UserDetailsImpl userDetails;
    protected static User user1;
    protected static User user2;
    private static boolean dataInit;
    private static DeptRepo deptRepoStatic;
    private static RoleRepo roleRepoStatic;
    private static UserRepo userRepoStatic;
    private static DeptService deptServiceStatic;
    private static RoleService roleServiceStatic;
    private static UserService userServiceStatic;

    @Autowired
    private DeptRepo deptRepo;
    @Autowired
    private RoleRepo roleRepo;
    @Autowired
    private UserRepo userRepo;
    @Autowired
    private DeptService deptService;
    @Autowired
    private RoleService roleService;
    @Autowired
    private UserService userService;
    @Autowired
    private PasswordEncoder passwordEncoder;

    @AfterAll
    static void afterAll() {
        userRepoStatic.deleteAll();
        roleRepoStatic.deleteAll();
        deptRepoStatic.deleteAll();
        userServiceStatic.clearCache();
        roleServiceStatic.clearCache();
        deptServiceStatic.clearCache();
        dataInit = false;
    }

    @BeforeEach
    public void baseSetUp() {
        if (!dataInit) {
            Dept dept1 = deptRepo.save(DeptBuilder.aDept("#", null).type(Dept.Type.总公司).name("总公司").build());
            Role role1 = roleRepo.save(RoleBuilder.aRole().type(Role.Type.系统管理员).dataScope(Role.DataScope.全局).deptType(Dept.Type.总公司).name(Role.Type.系统管理员.name()).build());
            Identity identity1 = new Identity(dept1, role1);
            Dept dept2 = deptRepo.save(DeptBuilder.aDept("#01", "#").type(Dept.Type.分公司).name("分公司1").build());
            Role role2 = roleRepo.save(RoleBuilder.aRole().type(Role.Type.部门经理).dataScope(Role.DataScope.部门).deptType(Dept.Type.分公司).name(Role.Type.部门经理.name()).build());
            Identity identity2 = new Identity(dept2, role2);
            user1 = userRepo.save(UserBuilder.anUser(identity1, Sets.newHashSet(identity1, identity2)).username("001").email("pengzheng@zsc.edu.cn").phone("13415366921").password(passwordEncoder.encode("admin")).build());
            roleService.init();
            deptService.init();
            userService.init();
            userDetails = UserDetailsImpl.from(user1);
            user2 = userRepo.save(UserBuilder.anUser(identity1, Sets.newHashSet(identity1)).username("002").email("13415366922@zsc.edu.cn").phone("13415366922").password(passwordEncoder.encode("user2")).build());
            deptService.init();
            roleService.init();
            userService.init();
            userDetails = UserDetailsImpl.from(user1);
            dataInit = true;
            deptRepoStatic = deptRepo;
            roleRepoStatic = roleRepo;
            userRepoStatic = userRepo;
            deptServiceStatic = deptService;
            roleServiceStatic = roleService;
            userServiceStatic = userService;
        }
    }
}
