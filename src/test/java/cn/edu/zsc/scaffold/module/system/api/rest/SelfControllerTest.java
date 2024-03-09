package cn.edu.zsc.scaffold.module.system.api.rest;

import cn.edu.zsc.scaffold.MockMvcConfigBase;
import cn.edu.zsc.scaffold.module.system.domain.*;
import cn.edu.zsc.scaffold.module.system.dto.*;
import cn.edu.zsc.scaffold.module.system.query.UserQuery;
import cn.edu.zsc.scaffold.module.system.service.SelfService;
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
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.patch;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

/**
 * @author pengzheng
 */
@WebMvcTest(SelfController.class)
class SelfControllerTest extends MockMvcConfigBase {

    @MockBean
    private SelfService service;

    @Test
    public void detail() throws Exception {
        when(service.detail(userDetails)).thenReturn(user);
        mockMvc.perform(get("/api/rest/self")
                .with(user(userDetails))
            )
            .andExpect(status().isOk())
            .andDo(document("self/detail"));
        verify(service).detail(userDetails);
    }

    @Test
    public void update() throws Exception {
        SelfUpdateDto dto = new SelfUpdateDto(user.name, user.phone, user.email, user.avatar);
        when(service.update(userDetails, dto)).thenReturn(user);
        mockMvc.perform(patch("/api/rest/self")
                .with(csrf().asHeader())
                .with(user(userDetails))
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(dto))
            )
            .andExpect(status().isOk())
            .andDo(document("self/update"));
        verify(service).update(userDetails, dto);
    }

    @Test
    public void updatePassword() throws Exception {
        SelfUpdatePasswordDto dto = new SelfUpdatePasswordDto(user.password, user.password, user.password);
        doNothing().when(service).updatePassword(userDetails, dto);
        mockMvc.perform(patch("/api/rest/self/update-password")
                .with(csrf().asHeader())
                .with(user(userDetails))
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(dto))
            )
            .andExpect(status().isOk())
            .andDo(document("self/update-password"));
        verify(service).updatePassword(userDetails, dto);
    }

    @Test
    public void switchIdentity() throws Exception {
        IdentityDto dto = new IdentityDto(user.identity.dept.id, user.identity.role.id);
        doNothing().when(service).switchIdentity(userDetails, dto);
        mockMvc.perform(patch("/api/rest/self/switch-identity")
                .with(csrf().asHeader())
                .with(user(userDetails))
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(dto))
            )
            .andExpect(status().isOk())
            .andDo(document("self/switch-identity"));
        verify(service).switchIdentity(userDetails, dto);
    }
}
