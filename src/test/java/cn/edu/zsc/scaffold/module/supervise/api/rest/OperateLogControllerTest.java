package cn.edu.zsc.scaffold.module.supervise.api.rest;

import cn.edu.zsc.scaffold.MockMvcConfigBase;
import cn.edu.zsc.scaffold.module.supervise.api.rest.OperateLogController;
import cn.edu.zsc.scaffold.module.supervise.domain.OperateLog;
import cn.edu.zsc.scaffold.module.supervise.domain.OperateLogBuilder;
import cn.edu.zsc.scaffold.module.supervise.service.OperateLogService;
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
@WebMvcTest(OperateLogController.class)
class OperateLogControllerTest extends MockMvcConfigBase {

    private static OperateLog operateLog;
    @MockBean
    private OperateLogService service;

    @BeforeAll
    public static void setUp() {
        operateLog = OperateLogBuilder.anOperateLog().build();
    }

    @Test
    public void page() throws Exception {
        List<OperateLog> operateLogs = Lists.newArrayList(operateLog);
        PageRequest pageable = PageRequest.of(0, 10, Sort.Direction.DESC, "loginTime");
        Page<OperateLog> page = new PageImpl<>(operateLogs, pageable, 1);
        when(service.page(any(), any())).thenReturn(page);
        mockMvc.perform(get("/api/rest/operate-log")
            .with(user(userDetails))
            .param("name", operateLog.name)
            .param("deptName", operateLog.deptName)
            .param("module", operateLog.module)
            .param("action", operateLog.action.name())
            .param("result", operateLog.result.name())
            .param("operateTimeBegin", operateLog.operateTime.minusDays(1).toString())
            .param("operateTimeBegin", operateLog.operateTime.plusDays(1).toString())
        )
            .andExpect(status().isOk())
            .andDo(document("operate-log/query"));
        verify(service).page(any(), any());
    }

}
