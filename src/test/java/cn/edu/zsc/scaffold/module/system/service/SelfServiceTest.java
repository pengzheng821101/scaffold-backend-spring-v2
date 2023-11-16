package cn.edu.zsc.scaffold.module.system.service;

import cn.edu.zsc.scaffold.framework.security.UserDetailsImpl;
import cn.edu.zsc.scaffold.module.system.domain.*;
import cn.edu.zsc.scaffold.module.system.dto.IdentityDto;
import cn.edu.zsc.scaffold.module.system.dto.SelfUpdateDto;
import cn.edu.zsc.scaffold.module.system.repo.DeptRepo;
import cn.edu.zsc.scaffold.module.system.repo.RoleRepo;
import cn.edu.zsc.scaffold.module.system.repo.UserRepo;
import com.google.common.collect.Sets;
import org.junit.jupiter.api.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.test.context.support.WithUserDetails;
import org.springframework.test.context.ActiveProfiles;

import javax.annotation.PostConstruct;

import static org.apache.commons.lang3.RandomStringUtils.randomAlphabetic;
import static org.apache.commons.lang3.RandomStringUtils.randomAlphanumeric;
import static org.junit.jupiter.api.Assertions.assertEquals;

/**
 * @author pengzheng
 */
@ActiveProfiles("test")
@SpringBootTest
class SelfServiceTest {

    @Autowired
    private SelfService service;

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

    private User user;
    private Identity identity1;
    private Identity identity2;
    private UserDetailsImpl userDetails;

    /**
     * 因为 @WithUserDetails 会在 @BeforeEach 之后执行。
     * 所以要在 @PostConstruct 中创建好对象
     */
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
        userService.init();
        userDetails = UserDetailsImpl.from(user);
    }

    @BeforeEach
    void setUp() {
        if (!userRepo.existsByUsername("001")) {
            init();
        }
    }

    @AfterEach
    void tearDown() {
        userRepo.deleteAll();
        deptRepo.deleteAll();
        roleRepo.deleteAll();
        deptService.clearCache();
        roleService.clearCache();
        userService.clearCache();
    }

    @Test
    void detail() {
        Assertions.assertEquals(user.username, service.detail(userDetails).username);
    }

    @Test
    void update() {
        SelfUpdateDto dto = new SelfUpdateDto(randomAlphabetic(8), "139" + randomAlphanumeric(8), randomAlphanumeric(8) + "@" + randomAlphanumeric(6) + ".com", randomAlphabetic(40));
        User self = service.update(userDetails, dto);
        assertEquals(self.email, dto.email);

    }

    @Test
    @Order(1)
    @WithUserDetails("001")
    void selfSwitchIdentity() {
        service.switchIdentity(userDetails, new IdentityDto(identity2.dept.id, identity2.role.id));
        Assertions.assertEquals(userService.getOne(user.getId()).identity, identity2);
        service.switchIdentity(userDetails, new IdentityDto(identity1.dept.id, identity1.role.id));
        Assertions.assertEquals(userService.getOne(user.getId()).identity, identity1);
    }

}
