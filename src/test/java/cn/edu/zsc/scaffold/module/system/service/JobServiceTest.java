package cn.edu.zsc.scaffold.module.system.service;

import cn.edu.zsc.scaffold.BaseServiceTest;
import cn.edu.zsc.scaffold.module.common.domain.EnableState;
import cn.edu.zsc.scaffold.module.system.domain.Job;
import cn.edu.zsc.scaffold.module.system.domain.JobBuilder;
import cn.edu.zsc.scaffold.module.system.domain.JobLog;
import cn.edu.zsc.scaffold.module.system.domain.JobLogBuilder;
import cn.edu.zsc.scaffold.module.system.req.JobReq;
import cn.edu.zsc.scaffold.module.system.query.JobLogQuery;
import cn.edu.zsc.scaffold.module.system.query.JobQuery;
import cn.edu.zsc.scaffold.module.system.repo.JobLogRepo;
import cn.edu.zsc.scaffold.module.system.repo.JobRepo;
import org.junit.jupiter.api.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.data.domain.Pageable;
import org.springframework.test.context.ActiveProfiles;

import java.util.Map;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

/**
 * @author pengzheng
 */
@ActiveProfiles("test")
@SpringBootTest
class JobServiceTest extends BaseServiceTest {

    @Autowired
    private JobService service;
    @Autowired
    private JobRepo repo;
    @Autowired
    private JobLogRepo logRepo;

    private Job job1;

    @BeforeEach
    void setUp() {
        job1 = repo.save(JobBuilder.aJob().name("job1").type("test").build());
        service.init();
    }

    @AfterEach
    void tearDown() {
        repo.deleteAll();
        logRepo.deleteAll();
    }

    @Test
    void page() {
        repo.save(JobBuilder.aJob().name("job2").build());
        repo.save(JobBuilder.aJob().name("job3").build());
        JobQuery query = new JobQuery("job1", null, null);
        assertEquals(1, service.page(query, Pageable.unpaged()).getContent().size());
        query.name = null;
        assertEquals(3, service.page(query, Pageable.unpaged()).getContent().size());
    }

    @Test
    void create() {
        JobReq req = new JobReq("job2", job1.type, job1.beanName, job1.methodName, job1.methodParams,
            job1.cron, job1.remark);
        Job job = service.create(req);
        Assertions.assertTrue(repo.existsById(job.id));
    }

    @Test
    void update() {
        JobReq req = new JobReq("job2", job1.type, job1.beanName, job1.methodName, job1.methodParams,
            job1.cron, job1.remark);
        Job job = service.update(req, job1.id);
        assertEquals(job.name, "job2");
    }

    @Test
    void delete() {
        service.delete(job1.id);
        Assertions.assertFalse(repo.existsById(job1.id));
    }

    @Test
    void toggle() {
        EnableState enableState = job1.enableState;
        Job job = service.toggle(job1.id);
        assertEquals(enableState, job.enableState == EnableState.启用 ?
            EnableState.停用 : EnableState.启用);
    }

    @Test
    void trigger() {
        boolean result = service.trigger(userDetails, job1.id);
        assertEquals(Boolean.TRUE, result);
    }

    @Test
    @Disabled
    void progress() throws Exception {
        service.trigger(userDetails, job1.id);
        Map<String, Double> map = service.progress(new String[]{job1.progressKey()});
        Thread.sleep(5000);
        assertTrue(map.containsKey(job1.progressKey()));
    }

    @Test
    void pageLog() {
        JobLog jobLog = JobLogBuilder.aJobLog().build();
        logRepo.save(jobLog);
        JobLogQuery query = new JobLogQuery(jobLog.jobId, jobLog.jobName, jobLog.jobType, jobLog.result, null, null);
        assertEquals(1, service.pageLog(query, Pageable.unpaged()).getContent().size());
    }

    @Test
    void createJobLog() {
        JobLog jobLog = service.createJobLog(JobLogBuilder.aJobLog().build());
        Assertions.assertTrue(logRepo.existsById(jobLog.id));
    }
}
