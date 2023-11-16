package cn.edu.zsc.scaffold.module.supervise.api.rest;

import cn.edu.zsc.scaffold.MockMvcConfigBase;
import cn.edu.zsc.scaffold.module.supervise.api.rest.OnlineUserController;
import cn.edu.zsc.scaffold.module.supervise.domain.OnlineUser;
import cn.edu.zsc.scaffold.module.supervise.domain.OnlineUserBuilder;
import cn.edu.zsc.scaffold.module.supervise.service.OnlineUserService;
import org.assertj.core.util.Lists;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageImpl;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Sort;
import org.springframework.test.web.servlet.request.MockMvcRequestBuilders;

import java.util.List;

import static org.mockito.Mockito.*;
import static org.springframework.restdocs.mockmvc.MockMvcRestDocumentation.document;
import static org.springframework.security.test.web.servlet.request.SecurityMockMvcRequestPostProcessors.csrf;
import static org.springframework.security.test.web.servlet.request.SecurityMockMvcRequestPostProcessors.user;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

/**
 * @author pengzheng
 */
@WebMvcTest(OnlineUserController.class)
class OnlineUserControllerTest extends MockMvcConfigBase {

    private static OnlineUser onlineUser;
    @MockBean
    private OnlineUserService service;

    @BeforeAll
    public static void setUp() {
        onlineUser = OnlineUserBuilder.anOnlineUser().build();
    }

    @Test
    public void page() throws Exception {
        List<OnlineUser> onlineUsers = Lists.newArrayList(onlineUser);
        PageRequest pageable = PageRequest.of(0, 10, Sort.Direction.DESC, "loginTime");
        Page<OnlineUser> page = new PageImpl<>(onlineUsers, pageable, 1);
        when(service.page(any(), any())).thenReturn(page);
        mockMvc.perform(get("/api/rest/online-user")
            .with(user(userDetails))
            .param("name", onlineUser.name)
            .param("deptName", onlineUser.deptName)
            .param("ip", onlineUser.ip)
            .param("loginTimeBegin", onlineUser.loginTime.minusDays(1).toString())
            .param("loginTimeEnd", onlineUser.loginTime.plusDays(1).toString())
        )
            .andExpect(status().isOk())
            .andDo(document("online-user/query"));
        verify(service).page(any(), any());
    }

    @Test
    void forceLogout() throws Exception {
        when(service.forceLogout(anyString())).thenReturn(onlineUser);
        mockMvc.perform(MockMvcRequestBuilders.delete("/api/rest/online-user/{username}", onlineUser.username)
            .with(csrf().asHeader())
            .with(user(userDetails))
        )
            .andExpect(status().isOk())
            .andDo(document("online-user/force-logout"));
        verify(service).forceLogout(anyString());
    }

}
