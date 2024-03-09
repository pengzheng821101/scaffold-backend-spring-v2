package cn.edu.zsc.scaffold.module.system.api.rest;

import cn.edu.zsc.scaffold.MockMvcConfigBase;
import cn.edu.zsc.scaffold.module.common.domain.EnableState;
import cn.edu.zsc.scaffold.module.system.domain.Dept;
import cn.edu.zsc.scaffold.module.system.domain.DeptBuilder;
import cn.edu.zsc.scaffold.module.system.dto.DeptCreateDto;
import cn.edu.zsc.scaffold.module.system.dto.DeptUpdateDto;
import cn.edu.zsc.scaffold.module.system.service.DeptService;
import org.assertj.core.util.Lists;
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

import static org.mockito.Mockito.*;
import static org.springframework.restdocs.mockmvc.MockMvcRestDocumentation.document;
import static org.springframework.security.test.web.servlet.request.SecurityMockMvcRequestPostProcessors.csrf;
import static org.springframework.security.test.web.servlet.request.SecurityMockMvcRequestPostProcessors.user;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

/**
 * @author pengzheng
 */
@WebMvcTest(DeptController.class)
class DeptControllerTest extends MockMvcConfigBase {

    private static Dept dept1;
    private static Dept dept2;
    @MockBean
    private DeptService service;

    @BeforeAll
    public static void setUp() {
        dept1 = DeptBuilder.aDept("#01", "#").name("dept1").build();
        dept2 = DeptBuilder.aDept("#02", "#").name("dept2").build();
    }

    @Test
    void list() throws Exception {
        List<Dept> list = Lists.newArrayList(dept1, dept2);
        when(service.list()).thenReturn(list);
        mockMvc.perform(get("/api/rest/dept/all").with(user(userDetails))).andExpect(status().isOk()).andDo(document("dept/all"));
        verify(service).list();
    }

    @Test
    void fuzzyQuery() throws Exception {
        List<Dept> list = Lists.newArrayList(dept1, dept2);
        when(service.list()).thenReturn(list);
        mockMvc.perform(get("/api/rest/dept/fuzzy").with(user(userDetails)).param("parentId", dept2.parentId).param("type", dept2.type.name()).param("name", dept2.name).param("enableState", EnableState.启用.name())).andExpect(status().isOk()).andDo(document("dept/fuzzy"));
        verify(service).list(any());
    }

    @Test
    void query() throws Exception {
        List<Dept> list = Lists.newArrayList(dept1, dept2);
        PageRequest pageable = PageRequest.of(0, 10, Sort.Direction.ASC, "parentId");
        Page<Dept> page = new PageImpl<>(list, pageable, 2);
        when(service.page(any(), any())).thenReturn(page);
        mockMvc.perform(get("/api/rest/dept").with(user(userDetails)).param("enableState", EnableState.启用.name())).andExpect(status().isOk()).andDo(document("dept/page"));
        verify(service).page(any(), any());
    }

    @Test
    void create() throws Exception {
        DeptCreateDto dto = new DeptCreateDto(dept1.id, dept1.parentId, dept1.name, dept1.type, dept1.principal, dept1.phone, dept1.remark);
        when(service.create(dto)).thenReturn(dept1);
        mockMvc.perform(post("/api/rest/dept").with(csrf().asHeader()).with(user(userDetails)).contentType(MediaType.APPLICATION_JSON).content(objectMapper.writeValueAsString(dto))).andExpect(status().isOk()).andDo(document("dept/create"));
        verify(service).create(dto);
    }

    @Test
    void update() throws Exception {
        DeptUpdateDto dto = new DeptUpdateDto(dept1.name, dept1.type, dept1.principal, dept1.phone, dept1.remark);
        when(service.update(dto, dept1.id)).thenReturn(dept1);
        mockMvc.perform(MockMvcRequestBuilders.patch("/api/rest/dept/{id}", dept1.id).with(csrf().asHeader()).with(user(userDetails)).contentType(MediaType.APPLICATION_JSON).content(objectMapper.writeValueAsString(dto))).andExpect(status().isOk()).andDo(document("dept/update"));
        verify(service).update(dto, dept1.id);
    }

    @Test
    void toggle() throws Exception {
        when(service.toggle(dept1.id)).thenReturn(dept1);
        mockMvc.perform(MockMvcRequestBuilders.patch("/api/rest/dept/{id}/toggle", dept1.id).with(csrf().asHeader()).with(user(userDetails))).andExpect(status().isOk()).andDo(document("dept/toggle"));
        verify(service).toggle(dept1.id);
    }
}
