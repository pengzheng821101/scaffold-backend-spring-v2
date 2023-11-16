package cn.edu.zsc.scaffold.module.system.api.rest;

import cn.edu.zsc.scaffold.MockMvcConfigBase;
import cn.edu.zsc.scaffold.module.system.domain.Attachment;
import cn.edu.zsc.scaffold.module.system.domain.AttachmentBuilder;
import cn.edu.zsc.scaffold.module.system.service.AttachmentService;
import org.junit.jupiter.api.AfterAll;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.core.io.FileSystemResource;
import org.springframework.mock.web.MockMultipartFile;
import org.springframework.security.test.context.support.WithMockUser;
import org.springframework.test.web.servlet.result.MockMvcResultMatchers;
import org.springframework.web.multipart.MultipartFile;

import java.io.File;
import java.time.LocalDateTime;

import static org.mockito.Mockito.*;
import static org.springframework.restdocs.mockmvc.MockMvcRestDocumentation.document;
import static org.springframework.security.test.web.servlet.request.SecurityMockMvcRequestPostProcessors.csrf;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.multipart;

/**
 * @author pengzheng
 */
@WebMvcTest(AttachmentController.class)
class AttachmentControllerTest extends MockMvcConfigBase {

    private static Attachment attachment;
    private static File file;
    @MockBean
    private AttachmentService service;

    @BeforeAll
    static void setUp() throws Exception {
        attachment = AttachmentBuilder.anAttachment()
            .id("0a20a3f76a9f7137e647c8b094c8b38cc1b854a6").filename("test.pdf")
            .mimeType("application/pdf").uploadAt(LocalDateTime.now()).build();
        file = new File("./test.txt");
        if (!file.exists()) {
            if (!file.createNewFile()) {
                throw new Exception("创建临时测试文件失败");
            }
        }
    }

    @AfterAll
    static void afterAll() {
        file.deleteOnExit();
    }

    @Test
    @WithMockUser
    void upload() throws Exception {
        when(service.store(any(), any(MultipartFile.class))).thenReturn(attachment);
        mockMvc.perform(multipart("/api/rest/attachment")
            .file(new MockMultipartFile("file", objectMapper.writeValueAsBytes("file")))
            .with(csrf().asHeader()))
            .andExpect(MockMvcResultMatchers.status().isOk())
            .andDo(document("attachment/upload"));
        verify(service).store(any(), any(MultipartFile.class));
    }

    @Test
    @WithMockUser
    void download() throws Exception {
        Attachment.Wrapper wrapper = new Attachment.Wrapper(attachment, new FileSystemResource(file));
        when(service.loadAsWrapper(attachment.id)).thenReturn(wrapper);
        mockMvc.perform(get("/api/rest/attachment/{id}", attachment.id))
            .andExpect(MockMvcResultMatchers.status().isOk())
            .andDo(document("attachment/download"));
        verify(service).loadAsWrapper(attachment.id);
    }

}
