package cn.edu.zsc.scaffold.module.system.api.rest;

import cn.edu.zsc.scaffold.MockMvcConfigBase;
import cn.edu.zsc.scaffold.module.system.domain.*;
import cn.edu.zsc.scaffold.module.system.req.IdentityReq;
import cn.edu.zsc.scaffold.module.system.req.UserCreateReq;
import cn.edu.zsc.scaffold.module.system.req.UserUpdateReq;
import cn.edu.zsc.scaffold.module.system.req.UserUpdatePasswordReq;
import cn.edu.zsc.scaffold.module.system.query.UserQuery;
import cn.edu.zsc.scaffold.module.system.service.UserService;
import org.assertj.core.util.Lists;
import org.assertj.core.util.Sets;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageImpl;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Sort;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.request.MockMvcRequestBuilders;

import java.util.List;
import java.util.Set;

import static org.mockito.Mockito.*;
import static org.springframework.restdocs.mockmvc.MockMvcRestDocumentation.document;
import static org.springframework.restdocs.mockmvc.RestDocumentationRequestBuilders.post;
import static org.springframework.security.test.web.servlet.request.SecurityMockMvcRequestPostProcessors.csrf;
import static org.springframework.security.test.web.servlet.request.SecurityMockMvcRequestPostProcessors.user;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

/**
 * @author pengzheng
 */
@WebMvcTest(UserController.class)
class UserControllerTest extends MockMvcConfigBase {

    private static User user1;
    private static Role role;
    private static Dept dept;
    @MockBean
    private UserService service;

    @BeforeAll
    public static void setUp() {
        Set<Authority> authorities = Sets.newLinkedHashSet(Authority.ROLE_CREATE, Authority.ROLE_UPDATE);
        role = RoleBuilder.aRole().name("role1").authorities(authorities).build();
        dept = DeptBuilder.aDept("#", null).build();
        Identity identity = new Identity(dept, role);
        Set<Identity> identities = Sets.newLinkedHashSet(identity);
        user1 = UserBuilder.anUser(identity, identities).username("001").phone("13415363421").name("管理员").build();
    }

    @Test
    public void page() throws Exception {
        List<User> users = Lists.newArrayList(user1);
        UserQuery query = new UserQuery(user1.username, user1.name, user1.phone, user1.email, user1.enableState,
            Sets.newLinkedHashSet(user1.identity.role.id), Sets.newLinkedHashSet(user1.identity.dept.id));
        PageRequest pageable = PageRequest.of(0, 10, Sort.Direction.DESC, "updateAt");
        Page<User> page = new PageImpl<>(users, pageable, 1);
        when(service.page(query, pageable)).thenReturn(page);
        mockMvc.perform(get("/api/rest/user")
                .with(user(userDetails))
                .param("username", query.username)
                .param("name", query.name)
                .param("phone", query.phone)
                .param("email", query.email)
                .param("enableState", query.enableState.name())
                .param("roleIds", role.id.toString())
                .param("deptIds", dept.id)
            )
            .andExpect(status().isOk())
            .andDo(document("user/query"));
        verify(service).page(query, pageable);
    }

    @Test
    public void create() throws Exception {
        UserCreateReq req = new UserCreateReq(user1.username, user1.name, user1.password, user1.phone,
            user1.email, user1.avatar, Sets.newLinkedHashSet(new IdentityReq(dept.id, role.id)),
            user1.remark);
        when(service.create(req)).thenReturn(user1);
        mockMvc.perform(post("/api/rest/user/")
                .with(csrf().asHeader())
                .with(user(userDetails))
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(req))
            )
            .andExpect(status().isOk())
            .andDo(document("user/create"));
        verify(service).create(req);
    }

    @Test
    public void update() throws Exception {
        UserUpdateReq req = new UserUpdateReq(user1.username, user1.name, user1.phone, user1.email, user1.avatar,
            Sets.newLinkedHashSet(new IdentityReq(dept.id, role.id)), user1.remark);
        when(service.update(req, user1.id)).thenReturn(user1);
        mockMvc.perform(MockMvcRequestBuilders.patch("/api/rest/user/{id}", user1.id)
                .with(csrf().asHeader())
                .with(user(userDetails))
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(req))
            )
            .andExpect(status().isOk())
            .andDo(document("user/update"));
        verify(service).update(req, user1.id);
    }

    @Test
    public void updatePassword() throws Exception {
        UserUpdatePasswordReq req = new UserUpdatePasswordReq(user1.password, user1.password);
            doNothing().when(service).updatePassword(req, user1.id);
        mockMvc.perform(MockMvcRequestBuilders.patch("/api/rest/user/{id}/update-password", user1.id)
                .with(csrf().asHeader())
                .with(user(userDetails))
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(req))
            )
            .andExpect(status().isOk())
            .andDo(document("user/update-password"));
        verify(service).updatePassword(req, user1.id);
    }

    @Test
    void toggle() throws Exception {
        when(service.toggle(user1.id)).thenReturn(user1);
        mockMvc.perform(MockMvcRequestBuilders.patch("/api/rest/user/{id}/toggle", user1.id)
                .with(csrf().asHeader())
                .with(user(userDetails))
            )
            .andExpect(status().isOk())
            .andDo(document("user/toggle"));
        verify(service).toggle(user1.id);
    }
}
