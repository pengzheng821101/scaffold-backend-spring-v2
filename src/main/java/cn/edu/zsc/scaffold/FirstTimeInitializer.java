package cn.edu.zsc.scaffold;

import cn.edu.zsc.scaffold.module.common.domain.EnableState;
import cn.edu.zsc.scaffold.module.system.domain.*;
import cn.edu.zsc.scaffold.module.system.repo.DeptRepo;
import cn.edu.zsc.scaffold.module.system.repo.UserRepo;
import cn.edu.zsc.scaffold.module.system.service.DeptService;
import cn.edu.zsc.scaffold.module.system.service.RoleService;
import cn.edu.zsc.scaffold.module.system.service.UserService;
import lombok.AllArgsConstructor;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Profile;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;

import java.util.Arrays;
import java.util.HashSet;
import java.util.Set;

/**
 * 系统初始化程序
 *
 * @author pengzheng
 */
@AllArgsConstructor
@Component
@Profile("!test")
public class FirstTimeInitializer implements CommandLineRunner {

    private final UserRepo userRepo;
    private final UserService userService;
    private final RoleService roleService;
    private final DeptRepo deptRepo;
    private final DeptService deptService;
    private final PasswordEncoder passwordEncoder;

    @Override
    public void run(String... args) {
        if (deptRepo.count() == 0L) {
            Dept dept = deptService.save(new Dept("#", null, "总公司", Dept.Type.总公司, EnableState.启用, "张三",
                "3415366123", ""));
            roleService.save(new Role(Role.Type.系统管理员.name(), Role.Type.系统管理员, Role.DataScope.全局,
                EnableState.启用, Dept.Type.总公司, new HashSet<>(Arrays.asList(Authority.values())), ""));
            Identity identity = new Identity(dept, roleService.getOne(Role.Type.系统管理员));
            Set<Identity> identities = new HashSet<>();
            identities.add(identity);
            userService.save(new User(null, "001", "管理员", passwordEncoder.encode("admin"),
                "13415366921", "admin@test.esri.com", null, EnableState.启用, "", identity, identities));
        }
    }

}
