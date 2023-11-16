package cn.edu.zsc.scaffold.module.supervise.api.rest;

import cn.edu.zsc.scaffold.MockMvcConfigBase;
import cn.edu.zsc.scaffold.module.supervise.api.rest.LoginLogController;
import cn.edu.zsc.scaffold.module.supervise.domain.LoginLog;
import cn.edu.zsc.scaffold.module.supervise.domain.LoginLogBuilder;
import cn.edu.zsc.scaffold.module.supervise.service.LoginLogService;
import org.assertj.core.util.Lists;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageImpl;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Sort;

import java.util.List;

import static org.mockito.Mockito.*;
import static org.springframework.restdocs.mockmvc.MockMvcRestDocumentation.document;
import static org.springframework.security.test.web.servlet.request.SecurityMockMvcRequestPostProcessors.user;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

/**
 * @author pengzheng
 */
@WebMvcTest(LoginLogController.class)
class LoginLogControllerTest extends MockMvcConfigBase {

    private static LoginLog loginLog;
    @MockBean
    private LoginLogService service;

    @BeforeAll
    public static void setUp() {
        loginLog = LoginLogBuilder.aLoginLog().build();
    }

    @Test
    public void page() throws Exception {
        List<LoginLog> loginLogs = Lists.newArrayList(loginLog);
        PageRequest pageable = PageRequest.of(0, 10, Sort.Direction.DESC, "loginTime");
        Page<LoginLog> page = new PageImpl<>(loginLogs, pageable, 1);
        when(service.page(any(), any())).thenReturn(page);
        mockMvc.perform(get("/api/rest/login-log")
            .with(user(userDetails))
            .param("name", loginLog.name)
            .param("deptName", loginLog.deptName)
            .param("ip", loginLog.ip)
            .param("loginTimeBegin", loginLog.loginTime.minusDays(1).toString())
            .param("loginTimeEnd", loginLog.loginTime.plusDays(1).toString())
        )
            .andExpect(status().isOk())
            .andDo(document("login-log/query"));
        verify(service).page(any(), any());
    }

}
