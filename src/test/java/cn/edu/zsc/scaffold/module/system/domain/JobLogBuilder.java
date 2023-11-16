package cn.edu.zsc.scaffold.module.system.domain;

import org.apache.commons.lang3.RandomUtils;

import java.time.LocalDateTime;

import static org.apache.commons.lang3.RandomStringUtils.randomAlphabetic;

/**
 * @author pengzheng
 */
public final class JobLogBuilder {
    public Long id;
    public Long jobId;
    public String jobName;
    public String jobType;
    public String jobBeanName;
    public String jobMethodName;
    public String jobMethodParams;
    public String message;
    public JobLog.Result result = JobLog.Result.成功;
    public LocalDateTime startTime;
    public Long duration;
    public String executor = "SYSTEM";

    private JobLogBuilder() {
        this.id = RandomUtils.nextLong(1, 100);
        this.jobId = RandomUtils.nextLong(1, 100);
        this.jobName = randomAlphabetic(5);
        this.jobType = randomAlphabetic(5);
        this.jobBeanName = "simulationJob";
        this.jobMethodName = "log";
        this.message = randomAlphabetic(5);
        this.startTime = LocalDateTime.now().minusDays(1L);
        this.duration = RandomUtils.nextLong(1, 100);
    }

    public static JobLogBuilder aJobLog() {
        return new JobLogBuilder();
    }

    public JobLogBuilder id(Long id) {
        this.id = id;
        return this;
    }

    public JobLogBuilder jobId(Long jobId) {
        this.jobId = jobId;
        return this;
    }

    public JobLogBuilder jobName(String jobName) {
        this.jobName = jobName;
        return this;
    }

    public JobLogBuilder jobType(String jobType) {
        this.jobType = jobType;
        return this;
    }

    public JobLogBuilder jobBeanName(String jobBeanName) {
        this.jobBeanName = jobBeanName;
        return this;
    }

    public JobLogBuilder jobMethodName(String jobMethodName) {
        this.jobMethodName = jobMethodName;
        return this;
    }

    public JobLogBuilder jobMethodParams(String jobMethodParams) {
        this.jobMethodParams = jobMethodParams;
        return this;
    }

    public JobLogBuilder message(String message) {
        this.message = message;
        return this;
    }

    public JobLogBuilder result(JobLog.Result result) {
        this.result = result;
        return this;
    }

    public JobLogBuilder startTime(LocalDateTime startTime) {
        this.startTime = startTime;
        return this;
    }

    public JobLogBuilder duration(Long duration) {
        this.duration = duration;
        return this;
    }

    public JobLogBuilder executor(String executor) {
        this.executor = executor;
        return this;
    }

    public JobLog build() {
        JobLog jobLog = new JobLog();
        jobLog.setId(id);
        jobLog.setJobId(jobId);
        jobLog.setJobName(jobName);
        jobLog.setJobType(jobType);
        jobLog.setJobBeanName(jobBeanName);
        jobLog.setJobMethodName(jobMethodName);
        jobLog.setJobMethodParams(jobMethodParams);
        jobLog.setMessage(message);
        jobLog.setResult(result);
        jobLog.setStartTime(startTime);
        jobLog.setDuration(duration);
        jobLog.setExecutor(executor);
        return jobLog;
    }
}
