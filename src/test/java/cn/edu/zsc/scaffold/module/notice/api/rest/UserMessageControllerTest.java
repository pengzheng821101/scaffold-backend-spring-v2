package cn.edu.zsc.scaffold.module.notice.api.rest;

import cn.edu.zsc.scaffold.MockMvcConfigBase;
import cn.edu.zsc.scaffold.module.notice.domain.Message;
import cn.edu.zsc.scaffold.module.notice.domain.MessageBuilder;
import cn.edu.zsc.scaffold.module.notice.domain.UserMessage;
import cn.edu.zsc.scaffold.module.notice.dto.UserMessageDto;
import cn.edu.zsc.scaffold.module.notice.query.MessageQuery;
import cn.edu.zsc.scaffold.module.notice.service.UserMessageService;
import cn.edu.zsc.scaffold.module.system.domain.Attachment;
import cn.edu.zsc.scaffold.module.system.domain.AttachmentBuilder;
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

import java.time.LocalDateTime;
import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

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
@WebMvcTest(UserMessageController.class)
class UserMessageControllerTest extends MockMvcConfigBase {

    private static UserMessage userMessage1;
    private static UserMessage userMessage2;

    @MockBean
    private UserMessageService service;

    @BeforeAll
    static void beforeAll() {
        Attachment attachment = AttachmentBuilder.anAttachment().build();
        List<Attachment> attachments = Lists.list(attachment);
        Message message1 = MessageBuilder.aMessage().attachments(attachments).build();
        Message message2 = MessageBuilder.aMessage().build();
        userMessage1 = new UserMessage(user, message1, false, null);
        userMessage2 = new UserMessage(user, message2, true, LocalDateTime.now().minusDays(1));
    }

    @Test
    void selfDetail() throws Exception {
        when(service.detail(any())).thenReturn(userMessage1);
        mockMvc.perform(get("/api/rest/message/self/{message-id}", userMessage1.message.id)
                .with(user(userDetails))
            )
            .andExpect(status().isOk())
            .andDo(document("message/self-detail"));
        verify(service).detail(any());
    }

    @Test
    void selfPage() throws Exception {
        List<UserMessage> userMessages = Lists.newArrayList(userMessage1, userMessage2);
        PageRequest pageable = PageRequest.of(0, 10, Sort.Direction.DESC, "message.createAt");
        Page<UserMessage> page = new PageImpl<>(userMessages, pageable, 2);
        when(service.page(any(), any())).thenReturn(page);
        mockMvc.perform(get("/api/rest/message/self")
                .with(user(userDetails))
            )
            .andExpect(status().isOk())
            .andDo(document("message/self-query"));
        verify(service).page(any(), any());
    }

    @Test
    void countUnread() throws Exception {
        when(service.countUnread(any())).thenReturn(1);
        mockMvc.perform(get("/api/rest/message/count-unread")
                .with(user(userDetails))
            )
            .andExpect(status().isOk())
            .andDo(document("message/count-unread"));
        verify(service).countUnread(any());
    }

    @Test
    void acknowledge() throws Exception {
        Set<Long> messageIds = Sets.newLinkedHashSet(userMessage1.id.messageId);
        when(service.markAsRead(any(), any())).thenReturn(1);
        mockMvc.perform(patch("/api/rest/message/acknowledge")
                .with(csrf().asHeader())
                .with(user(userDetails))
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(new MessageQuery(messageIds)))
            )
            .andExpect(status().isOk())
            .andDo(document("message/acknowledge"));
        verify(service).markAsRead(any(), any());
    }

    @Test
    void detail() throws Exception {
        when(service.detail(any())).thenReturn(userMessage1);
        mockMvc.perform(get("/api/rest/message/{user-id}/{message-id}",
                userMessage1.user.id, userMessage1.message.id)
                .with(user(userDetails))
            )
            .andExpect(status().isOk())
            .andDo(document("message/detail"));
        verify(service).detail(any());
    }

    @Test
    void page() throws Exception {
        List<UserMessage> userMessages = Lists.newArrayList(userMessage1, userMessage2);
        PageRequest pageable = PageRequest.of(0, 10, Sort.Direction.DESC, "message.createAt");
        Page<UserMessage> page = new PageImpl<>(userMessages, pageable, 2);
        when(service.page(any(), any())).thenReturn(page);
        mockMvc.perform(get("/api/rest/message")
                .with(user(userDetails))
            )
            .andExpect(status().isOk())
            .andDo(document("message/query"));
        verify(service).page(any(), any());
    }

    @Test
    void create() throws Exception {
        Message message = userMessage1.message;
        Set<Long> userIds = Sets.newLinkedHashSet(userMessage1.user.id);
        Set<String> attachmentIds = message.attachments.stream().map(Attachment::getId).collect(Collectors.toSet());
        UserMessageDto dto = new UserMessageDto(userIds, message.type, message.email, message.sms, message.html,
            message.title, message.content, attachmentIds);
        when(service.createByAdmin(any())).thenReturn(Lists.list(userMessage1));
        mockMvc.perform(post("/api/rest/message")
                .with(csrf().asHeader())
                .with(user(userDetails))
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(dto))
            )
            .andExpect(status().isOk())
            .andDo(document("message/create"));
        verify(service).createByAdmin(any());
    }

}
