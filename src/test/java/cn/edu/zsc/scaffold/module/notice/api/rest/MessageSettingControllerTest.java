package cn.edu.zsc.scaffold.module.notice.api.rest;

import cn.edu.zsc.scaffold.MockMvcConfigBase;
import cn.edu.zsc.scaffold.module.notice.domain.MessageSetting;
import cn.edu.zsc.scaffold.module.notice.domain.MessageSettingBuilder;
import cn.edu.zsc.scaffold.module.notice.domain.MessageType;
import cn.edu.zsc.scaffold.module.notice.req.MessageSettingReq;
import cn.edu.zsc.scaffold.module.notice.service.MessageSettingService;
import org.assertj.core.util.Lists;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.request.MockMvcRequestBuilders;

import java.util.List;

import static org.mockito.Mockito.*;
import static org.springframework.restdocs.mockmvc.MockMvcRestDocumentation.document;
import static org.springframework.security.test.web.servlet.request.SecurityMockMvcRequestPostProcessors.csrf;
import static org.springframework.security.test.web.servlet.request.SecurityMockMvcRequestPostProcessors.user;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.patch;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

/**
 * @author pengzheng
 */
@WebMvcTest(MessageSettingController.class)
class MessageSettingControllerTest extends MockMvcConfigBase {

    private static MessageSetting setting1;
    private static MessageSetting setting2;
    @MockBean
    private MessageSettingService settingService;

    @BeforeAll
    static void beforeAll() {
        setting1 = MessageSettingBuilder.aMessageSetting().id(MessageType.测试).build();
        setting2 = MessageSettingBuilder.aMessageSetting().id(MessageType.重置密码).build();

    }

    @Test
    void all() throws Exception {
        List<MessageSetting> messageSettings = Lists.newArrayList(setting1, setting2);
        when(settingService.list()).thenReturn(messageSettings);
        mockMvc.perform(get("/api/rest/message-setting/all")
                .with(user(userDetails))
            )
            .andExpect(status().isOk())
            .andDo(document("message/setting-all"));
        verify(settingService).list();
    }

    @Test
    void update() throws Exception {
        MessageSettingReq req = new MessageSettingReq(setting1.email, setting1.sms, setting1.template, setting1.remark);
        when(settingService.update(any(), any())).thenReturn(setting1);
        mockMvc.perform(patch("/api/rest/message-setting/{id}", setting1.id)
                .with(csrf().asHeader())
                .with(user(userDetails))
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(req))
            )
            .andExpect(status().isOk())
            .andDo(document("message/setting-update"));
        verify(settingService).update(any(), any());
    }

    @Test
    void toggle() throws Exception {
        when(settingService.toggle(setting1.id)).thenReturn(setting1);
        mockMvc.perform(MockMvcRequestBuilders.patch("/api/rest/message-setting/{id}/toggle", setting1.id)
                .with(csrf().asHeader())
                .with(user(userDetails))
            )
            .andExpect(status().isOk())
            .andDo(document("message/setting-toggle"));
        verify(settingService).toggle(setting1.id);
    }

}
