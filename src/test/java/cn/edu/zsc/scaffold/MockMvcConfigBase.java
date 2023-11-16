package cn.edu.zsc.scaffold;

import cn.edu.zsc.scaffold.framework.security.CustomAccessDeniedHandler;
import cn.edu.zsc.scaffold.framework.security.CustomAuthenticationFailureHandler;
import cn.edu.zsc.scaffold.framework.security.CustomAuthenticationSuccessHandler;
import cn.edu.zsc.scaffold.framework.security.UserDetailsImpl;
import cn.edu.zsc.scaffold.module.system.domain.*;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.assertj.core.util.Sets;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.extension.ExtendWith;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.restdocs.AutoConfigureRestDocs;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.context.annotation.Import;
import org.springframework.security.core.session.SessionRegistry;
import org.springframework.test.context.ActiveProfiles;
import org.springframework.test.context.junit.jupiter.SpringExtension;
import org.springframework.test.web.servlet.MockMvc;

import javax.sql.DataSource;
import java.util.Arrays;
import java.util.HashSet;
import java.util.Set;

/**
 * @author pengzheng
 */
@ExtendWith(SpringExtension.class)
@AutoConfigureRestDocs
@ActiveProfiles("test")
@Import({RestAutoDocConfig.class})
abstract public class MockMvcConfigBase {

    protected static UserDetailsImpl userDetails;
    protected static User user;
    @MockBean
    protected DataSource dataSource;
    @MockBean
    protected SessionRegistry sessionRegistry;
    @MockBean
    protected CustomAuthenticationSuccessHandler customAuthenticationSuccessHandler;
    @MockBean
    protected CustomAuthenticationFailureHandler customAuthenticationFailureHandler;
    @MockBean
    protected CustomAccessDeniedHandler customAccessDeniedHandler;
    @Autowired
    protected MockMvc mockMvc;
    @Autowired
    protected ObjectMapper objectMapper;

    @BeforeAll
    public static void setup() {
        Dept dept = DeptBuilder.aDept("#", null).name("总公司").type(Dept.Type.总公司).build();
        Role role =
            RoleBuilder.aRole().deptType(Dept.Type.总公司).authorities(new HashSet<>(Arrays.asList(Authority.values()))).build();
        Identity identity = new Identity(dept, role);
        Set<Identity> identities = Sets.newLinkedHashSet(identity);
        user = UserBuilder.anUser(identity, identities).build();
        userDetails = UserDetailsImpl.from(user);
    }
}
