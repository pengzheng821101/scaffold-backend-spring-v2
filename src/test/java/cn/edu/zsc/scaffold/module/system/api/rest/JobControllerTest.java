package cn.edu.zsc.scaffold.module.system.api.rest;

import cn.edu.zsc.scaffold.MockMvcConfigBase;
import cn.edu.zsc.scaffold.module.system.domain.Job;
import cn.edu.zsc.scaffold.module.system.domain.JobBuilder;
import cn.edu.zsc.scaffold.module.system.domain.JobLog;
import cn.edu.zsc.scaffold.module.system.domain.JobLogBuilder;
import cn.edu.zsc.scaffold.module.system.dto.JobDto;
import cn.edu.zsc.scaffold.module.system.service.JobService;
import org.apache.commons.lang3.RandomUtils;
import org.assertj.core.util.Lists;
import org.assertj.core.util.Maps;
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
import java.util.Map;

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
@WebMvcTest(JobController.class)
class JobControllerTest extends MockMvcConfigBase {

    private static Job job1;
    private static Job job2;
    @MockBean
    private JobService service;

    @BeforeAll
    public static void setUp() {
        job1 = JobBuilder.aJob().name("job1").type("test").build();
        job2 = JobBuilder.aJob().name("job2").type("test").methodName("log2").cron("0 0 1 ? * 1").build();
    }

    @Test
    public void page() throws Exception {
        List<Job> jobs = Lists.newArrayList(job1, job2);
        PageRequest pageable = PageRequest.of(0, 10, Sort.Direction.DESC, "updateAt");
        Page<Job> page = new PageImpl<>(jobs, pageable, 2);
        when(service.page(any(), any())).thenReturn(page);
        mockMvc.perform(get("/api/rest/job")
            .with(user(userDetails))
            .param("name", "job")
            .param("type", job1.type)
            .param("enableState", job1.enableState.name())
        )
            .andExpect(status().isOk())
            .andDo(document("job/query"));
        verify(service).page(any(), any());
    }

    @Test
    public void progress() throws Exception {
        Map<String, Double> progress = Maps.newHashMap(job1.progressKey(), RandomUtils.nextDouble(0, 100));
        progress.put(job2.progressKey(), RandomUtils.nextDouble(0, 100));
        when(service.progress(any())).thenReturn(progress);
        mockMvc.perform(get("/api/rest/job/progress")
            .with(user(userDetails))
            .param("progressKeys", job1.progressKey(), job2.progressKey())
        )
            .andExpect(status().isOk())
            .andDo(document("job/progress"));
        verify(service).progress(any());
    }

    @Test
    public void create() throws Exception {
        JobDto dto = new JobDto(job1.name, job1.type, job1.beanName, job1.methodName, job1.methodParams,
            job1.cron, job1.remark);
        when(service.create(any())).thenReturn(job1);
        mockMvc.perform(post("/api/rest/job/")
            .with(csrf().asHeader())
            .with(user(userDetails))
            .contentType(MediaType.APPLICATION_JSON)
            .content(objectMapper.writeValueAsString(dto))
        )
            .andExpect(status().isOk())
            .andDo(document("job/create"));
        verify(service).create(any());
    }

    @Test
    public void update() throws Exception {
        JobDto dto = new JobDto(job1.name, job1.type, job1.beanName, job1.methodName, job1.methodParams,
            job1.cron, job1.remark);
        when(service.update(any(), anyLong())).thenReturn(job1);
        mockMvc.perform(patch("/api/rest/job/{id}", job1.id)
            .with(csrf().asHeader())
            .with(user(userDetails))
            .contentType(MediaType.APPLICATION_JSON)
            .content(objectMapper.writeValueAsString(dto))
        )
            .andExpect(status().isOk())
            .andDo(document("job/update"));
        verify(service).update(any(), anyLong());
    }

    @Test
    void toggle() throws Exception {
        when(service.toggle(anyLong())).thenReturn(job1);
        mockMvc.perform(patch("/api/rest/job/{id}/toggle", job1.id)
            .with(csrf().asHeader())
            .with(user(userDetails))
        )
            .andExpect(status().isOk())
            .andDo(document("job/toggle"));
        verify(service).toggle(anyLong());
    }

    @Test
    void trigger() throws Exception {
        when(service.trigger(any(), anyLong())).thenReturn(Boolean.TRUE);
        mockMvc.perform(patch("/api/rest/job/{id}/trigger", job1.id)
            .with(csrf().asHeader())
            .with(user(userDetails))
        )
            .andExpect(status().isOk())
            .andDo(document("job/trigger"));
        verify(service).trigger(any(), anyLong());
    }

    @Test
    void delete() throws Exception {
        when(service.delete(anyLong())).thenReturn(job1);
        mockMvc.perform(MockMvcRequestBuilders.delete("/api/rest/job/{id}", job1.id)
            .with(csrf().asHeader())
            .with(user(userDetails))
        )
            .andExpect(status().isOk())
            .andDo(document("job/delete"));
        verify(service).delete(anyLong());
    }

    @Test
    public void pageLog() throws Exception {
        JobLog jobLog = JobLogBuilder.aJobLog().build();
        List<JobLog> jobLogs = Lists.list(jobLog);
        PageRequest pageable = PageRequest.of(0, 10, Sort.Direction.DESC, "createAt");
        Page<JobLog> page = new PageImpl<>(jobLogs, pageable, 1);
        when(service.pageLog(any(), any())).thenReturn(page);
        mockMvc.perform(get("/api/rest/job/log")
            .with(user(userDetails))
            .param("jobId", jobLog.jobId.toString())
            .param("jobName", jobLog.jobName)
            .param("jobType", jobLog.jobType)
            .param("startTimeBegin", jobLog.startTime.minusDays(1).toString())
            .param("startTimeEnd", jobLog.startTime.plusDays(1).toString())
        )
            .andExpect(status().isOk())
            .andDo(document("job/log"));
        verify(service).pageLog(any(), any());
    }

}
