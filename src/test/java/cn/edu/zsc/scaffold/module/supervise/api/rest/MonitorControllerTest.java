package cn.edu.zsc.scaffold.module.supervise.api.rest;

import cn.edu.zsc.scaffold.MockMvcConfigBase;
import cn.edu.zsc.scaffold.module.supervise.api.rest.MonitorController;
import org.junit.jupiter.api.Test;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;

import static org.springframework.restdocs.mockmvc.MockMvcRestDocumentation.document;
import static org.springframework.security.test.web.servlet.request.SecurityMockMvcRequestPostProcessors.user;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

/**
 * @author pengzheng
 */
@WebMvcTest(MonitorController.class)
class MonitorControllerTest extends MockMvcConfigBase {

    @Test
    public void serverInfo() throws Exception {
        mockMvc.perform(get("/api/rest/monitor/server")
            .with(user(userDetails))
        )
            .andExpect(status().isOk())
            .andDo(document("monitor/server"));
    }

}
