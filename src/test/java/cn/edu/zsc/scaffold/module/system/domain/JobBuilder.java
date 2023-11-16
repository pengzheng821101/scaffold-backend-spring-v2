package cn.edu.zsc.scaffold.module.system.domain;

import cn.edu.zsc.scaffold.module.common.domain.BaseEntityBuilder;
import cn.edu.zsc.scaffold.module.common.domain.EnableState;

import java.time.LocalDateTime;

import static org.apache.commons.lang3.RandomStringUtils.randomAlphabetic;

/**
 * @author pengzheng
 */
public final class JobBuilder extends BaseEntityBuilder {

    public String name;
    public String type;
    public String beanName;
    public String methodName;
    public String methodParams;
    public String cron;
    public String remark;
    public EnableState enableState = EnableState.启用;

    private JobBuilder() {
        this.name = randomAlphabetic(5);
        this.type = randomAlphabetic(5);
        this.beanName = "simulationJob";
        this.methodName = "log";
        this.cron = "0 0 1 ? * 7";
    }

    public static JobBuilder aJob() {
        return new JobBuilder();
    }

    public JobBuilder id(Long id) {
        this.id = id;
        return this;
    }

    public JobBuilder remark(String remark) {
        this.remark = remark;
        return this;
    }

    public JobBuilder createAt(LocalDateTime createAt) {
        this.createAt = createAt;
        return this;
    }

    public JobBuilder updateAt(LocalDateTime updateAt) {
        this.updateAt = updateAt;
        return this;
    }

    public JobBuilder name(String name) {
        this.name = name;
        return this;
    }

    public JobBuilder type(String type) {
        this.type = type;
        return this;
    }

    public JobBuilder beanName(String beanName) {
        this.beanName = beanName;
        return this;
    }

    public JobBuilder methodName(String methodName) {
        this.methodName = methodName;
        return this;
    }

    public JobBuilder methodParams(String methodParams) {
        this.methodParams = methodParams;
        return this;
    }

    public JobBuilder cron(String cron) {
        this.cron = cron;
        return this;
    }

    public JobBuilder enableState(EnableState enableState) {
        this.enableState = enableState;
        return this;
    }

    public Job build() {
        Job job = new Job();
        job.setId(id);
        job.setRemark(remark);
        job.setCreateAt(createAt);
        job.setUpdateAt(updateAt);
        job.setName(name);
        job.setType(type);
        job.setBeanName(beanName);
        job.setMethodName(methodName);
        job.setMethodParams(methodParams);
        job.setCron(cron);
        job.setEnableState(enableState);
        return job;
    }
}
