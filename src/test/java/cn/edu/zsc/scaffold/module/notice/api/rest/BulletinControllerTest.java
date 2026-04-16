package cn.edu.zsc.scaffold.module.notice.api.rest;

import cn.edu.zsc.scaffold.MockMvcConfigBase;
import cn.edu.zsc.scaffold.module.notice.domain.Bulletin;
import cn.edu.zsc.scaffold.module.notice.domain.BulletinBuilder;
import cn.edu.zsc.scaffold.module.notice.req.BulletinReq;
import cn.edu.zsc.scaffold.module.notice.service.BulletinService;
import cn.edu.zsc.scaffold.module.system.domain.Attachment;
import cn.edu.zsc.scaffold.module.system.domain.AttachmentBuilder;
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
import static org.springframework.restdocs.mockmvc.RestDocumentationRequestBuilders.post;
import static org.springframework.security.test.web.servlet.request.SecurityMockMvcRequestPostProcessors.csrf;
import static org.springframework.security.test.web.servlet.request.SecurityMockMvcRequestPostProcessors.user;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.patch;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

/**
 * @author pengzheng
 */
@WebMvcTest(BulletinController.class)
class BulletinControllerTest extends MockMvcConfigBase {

    private static Bulletin bulletin1;
    private static Bulletin bulletin2;
    private static Bulletin bulletin3;

    @MockBean
    private BulletinService service;

    @BeforeAll
    static void beforeAll() {
        Attachment attachment = AttachmentBuilder.anAttachment().build();
        List<Attachment> attachments = Lists.list(attachment);
        bulletin1 = BulletinBuilder.aBulletin().attachments(attachments).build();
        bulletin2 = BulletinBuilder.aBulletin().state(Bulletin.State.已发布).attachments(attachments).build();
        bulletin3 = BulletinBuilder.aBulletin().state(Bulletin.State.已关闭).attachments(attachments).build();
    }

    @Test
    void selfDetail() throws Exception {
        when(service.detail(any(), any())).thenReturn(bulletin1);
        mockMvc.perform(get("/api/rest/bulletin/self/{id}", bulletin1.id)
            .with(user(userDetails))
        )
            .andExpect(status().isOk())
            .andDo(document("bulletin/self-detail"));
        verify(service).detail(any(), any());
    }

    @Test
    void selfPage() throws Exception {
        List<Bulletin> bulletins = Lists.newArrayList(bulletin1);
        PageRequest pageable = PageRequest.of(0, 10, Sort.Direction.DESC, "updateAt");
        Page<Bulletin> page = new PageImpl<>(bulletins, pageable, 1);
        when(service.page(any(), any())).thenReturn(page);
        mockMvc.perform(get("/api/rest/bulletin/self")
            .with(user(userDetails))
            .param("title", bulletin1.title)
            .param("publishTimeBegin", bulletin1.publishTime.minusDays(1).toString())
            .param("publishTimeEnd", bulletin1.publishTime.plusDays(1).toString())
        )
            .andExpect(status().isOk())
            .andDo(document("bulletin/self-query"));
        verify(service).page(any(), any());
    }

    @Test
    void detail() throws Exception {
        when(service.detail(any(), any())).thenReturn(bulletin2);
        mockMvc.perform(get("/api/rest/bulletin/{id}", bulletin2.id)
            .with(user(userDetails))
        )
            .andExpect(status().isOk())
            .andDo(document("bulletin/detail"));
        verify(service).detail(any(), any());
    }

    @Test
    void page() throws Exception {
        List<Bulletin> bulletins = Lists.newArrayList(bulletin1, bulletin2);
        PageRequest pageable = PageRequest.of(0, 10, Sort.Direction.DESC, "updateAt");
        Page<Bulletin> page = new PageImpl<>(bulletins, pageable, 2);
        when(service.page(any(), any())).thenReturn(page);
        mockMvc.perform(get("/api/rest/bulletin")
            .with(user(userDetails))
            .param("state", bulletin1.state.toString())
            .param("state", bulletin2.state.toString())
        )
            .andExpect(status().isOk())
            .andDo(document("bulletin/query"));
        verify(service).page(any(), any());
    }

    @Test
    void create() throws Exception {
        BulletinReq req = new BulletinReq(bulletin1.title, bulletin1.top, bulletin1.content,
            bulletin1.remark, null);
        when(service.create(any(), any())).thenReturn(bulletin1);
        mockMvc.perform(post("/api/rest/bulletin")
            .with(csrf().asHeader())
            .with(user(userDetails))
            .contentType(MediaType.APPLICATION_JSON)
            .content(objectMapper.writeValueAsString(req))
        )
            .andExpect(status().isOk())
            .andDo(document("bulletin/create"));
        verify(service).create(any(), any());
    }

    @Test
    void update() throws Exception {
        BulletinReq req = new BulletinReq(bulletin1.title, bulletin1.top, bulletin1.content,
            bulletin1.remark, null);
        when(service.update(any(), any(), any())).thenReturn(bulletin1);
        mockMvc.perform(patch("/api/rest/bulletin/{id}", bulletin1.id)
            .with(csrf().asHeader())
            .with(user(userDetails))
            .contentType(MediaType.APPLICATION_JSON)
            .content(objectMapper.writeValueAsString(req))
        )
            .andExpect(status().isOk())
            .andDo(document("bulletin/update"));
        verify(service).update(any(), any(), any());
    }

    @Test
    void toggleTop() throws Exception {
        when(service.toggleTop(anyLong())).thenReturn(bulletin1);
        mockMvc.perform(MockMvcRequestBuilders.patch("/api/rest/bulletin/{id}/toggle-top", bulletin1.id)
            .with(csrf().asHeader())
            .with(user(userDetails))
        )
            .andExpect(status().isOk())
            .andDo(document("bulletin/toggle-top"));
        verify(service).toggleTop(anyLong());
    }

    @Test
    void publish() throws Exception {
        when(service.publish(any(), anyLong())).thenReturn(bulletin2);
        mockMvc.perform(patch("/api/rest/bulletin/{id}/publish", bulletin2.id)
            .with(csrf().asHeader())
            .with(user(userDetails))
        )
            .andExpect(status().isOk())
            .andDo(document("bulletin/publish"));
        verify(service).publish(any(), anyLong());
    }

    @Test
    void close() throws Exception {
        when(service.close(any(), anyLong())).thenReturn(bulletin3);
        mockMvc.perform(patch("/api/rest/bulletin/{id}/close", bulletin3.id)
            .with(csrf().asHeader())
            .with(user(userDetails))
        )
            .andExpect(status().isOk())
            .andDo(document("bulletin/close"));
        verify(service).close(any(), anyLong());
    }

    @Test
    void delete() throws Exception {
        when(service.delete(anyLong())).thenReturn(bulletin1);
        mockMvc.perform(MockMvcRequestBuilders.delete("/api/rest/bulletin/{id}", bulletin1.id)
            .with(csrf().asHeader())
            .with(user(userDetails))
        )
            .andExpect(status().isOk())
            .andDo(document("bulletin/delete"));
        verify(service).delete(anyLong());
    }
}
