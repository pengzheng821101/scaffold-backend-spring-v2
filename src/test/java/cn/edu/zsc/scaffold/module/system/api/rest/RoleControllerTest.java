package cn.edu.zsc.scaffold.module.system.api.rest;

import cn.edu.zsc.scaffold.MockMvcConfigBase;
import cn.edu.zsc.scaffold.module.system.domain.Authority;
import cn.edu.zsc.scaffold.module.system.domain.Dept;
import cn.edu.zsc.scaffold.module.system.domain.Role;
import cn.edu.zsc.scaffold.module.system.domain.RoleBuilder;
import cn.edu.zsc.scaffold.module.system.dto.RoleDto;
import cn.edu.zsc.scaffold.module.system.service.RoleService;
import org.assertj.core.util.Lists;
import org.assertj.core.util.Sets;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.http.MediaType;

import java.util.List;
import java.util.Set;

import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;
import static org.springframework.restdocs.mockmvc.MockMvcRestDocumentation.document;
import static org.springframework.security.test.web.servlet.request.SecurityMockMvcRequestPostProcessors.csrf;
import static org.springframework.security.test.web.servlet.request.SecurityMockMvcRequestPostProcessors.user;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

/**
 * @author pengzheng
 */
@WebMvcTest(RoleController.class)
class RoleControllerTest extends MockMvcConfigBase {

    private static Role role1;
    private static Role role2;
    @MockBean
    private RoleService service;

    @BeforeAll
    public static void setUp() {
        Set<Authority> authorities = Sets.newLinkedHashSet(Authority.ROLE_CREATE, Authority.ROLE_UPDATE);
        Set<Dept.Type> deptTypes = Sets.newLinkedHashSet(Dept.Type.总公司);
        role1 = RoleBuilder.aRole().name("role1").authorities(authorities).build();
        role2 = RoleBuilder.aRole().name("role2").authorities(authorities).build();
    }

    @Test
    void list() throws Exception {
        List<Role> list = Lists.newArrayList(role1, role2);
        when(service.list()).thenReturn(list);
        mockMvc.perform(get("/api/rest/role/all")
            .with(user(userDetails))
        )
            .andExpect(status().isOk())
            .andDo(document("role/all"));
        verify(service).list();
    }

    @Test
    void create() throws Exception {
        RoleDto dto = new RoleDto(role1.name, role1.dataScope, role1.deptType, role1.remark, role1.authorities);
        when(service.create(dto)).thenReturn(role1);
        mockMvc.perform(post("/api/rest/role")
            .with(csrf().asHeader())
            .with(user(userDetails))
            .contentType(MediaType.APPLICATION_JSON)
            .content(objectMapper.writeValueAsString(dto))
        )
            .andExpect(status().isOk())
            .andDo(document("role/create"));
        verify(service).create(dto);
    }

    @Test
    void update() throws Exception {
        RoleDto dto = new RoleDto("otherName", role1.dataScope, role1.deptType, role1.remark, role1.authorities);
        when(service.update(dto, role1.id)).thenReturn(role1);
        mockMvc.perform(patch("/api/rest/role/{id}", role1.id)
            .with(csrf().asHeader())
            .with(user(userDetails))
            .contentType(MediaType.APPLICATION_JSON)
            .content(objectMapper.writeValueAsString(dto))
        )
            .andExpect(status().isOk())
            .andDo(document("role/update"));
        verify(service).update(dto, role1.id);
    }

    @Test
    void toggle() throws Exception {
        when(service.toggle(role1.id)).thenReturn(role1);
        mockMvc.perform(patch("/api/rest/role/{id}/toggle", role1.id)
            .with(csrf().asHeader())
            .with(user(userDetails))
        )
            .andExpect(status().isOk())
            .andDo(document("role/toggle"));
        verify(service).toggle(role1.id);
    }
}
