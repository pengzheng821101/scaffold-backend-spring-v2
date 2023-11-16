package cn.edu.zsc.scaffold.module.system.service;

import cn.edu.zsc.scaffold.framework.security.UserDetailsImpl;
import cn.edu.zsc.scaffold.module.common.domain.EnableState;
import cn.edu.zsc.scaffold.module.common.service.BaseService;
import cn.edu.zsc.scaffold.module.system.domain.Job;
import cn.edu.zsc.scaffold.module.system.domain.JobLog;
import cn.edu.zsc.scaffold.module.system.dto.JobDto;
import cn.edu.zsc.scaffold.module.system.query.JobLogQuery;
import cn.edu.zsc.scaffold.module.system.query.JobQuery;
import cn.edu.zsc.scaffold.module.system.repo.JobLogRepo;
import cn.edu.zsc.scaffold.module.system.repo.JobRepo;
import cn.edu.zsc.scaffold.schedule.ScheduleUtils;
import org.quartz.CronTrigger;
import org.quartz.Scheduler;
import org.springframework.beans.BeanUtils;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import javax.annotation.PostConstruct;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * 调度任务Service
 *
 * @author pengzheng
 */
@Service
public class JobService extends BaseService<Job, Long, JobRepo> {

    private final Scheduler scheduler;
    private final JobLogRepo jobLogRepo;

    public JobService(Scheduler scheduler, JobLogRepo jobLogRepo, JobRepo repo) {
        this.scheduler = scheduler;
        this.jobLogRepo = jobLogRepo;
        this.repo = repo;
    }

    /**
     * 初始化，加载所有调度任务
     */
    @PostConstruct
    public void init() {
        List<Job> jobList = repo.findAll();
        for (Job job : jobList) {
            CronTrigger cronTrigger = ScheduleUtils.getCronTrigger(scheduler, job.id);
            if (cronTrigger == null) {
                ScheduleUtils.createScheduleJob(scheduler, job);
            } else {
                ScheduleUtils.updateScheduleJob(scheduler, job);
            }
        }
    }

    /**
     * 分页查询
     *
     * @param query    查询表单
     * @param pageable 分页
     * @return 分页数据
     */
    public Page<Job> page(JobQuery query, Pageable pageable) {
        return repo.page(query, pageable);
    }

    /**
     * 新建任务
     *
     * @param dto 表单数据
     * @return 新建的任务
     */
    public Job create(JobDto dto) {
        Job job = newObject();
        BeanUtils.copyProperties(dto, job);
        Job created = save(job);
        ScheduleUtils.createScheduleJob(scheduler, created);
        return created;
    }

    /**
     * 更新任务
     *
     * @param dto 表单数据
     * @param id  ID
     * @return 更新后的任务
     */
    public Job update(JobDto dto, Long id) {
        Job job = getOne(id);
        BeanUtils.copyProperties(dto, job);
        Job updated = save(job);
        ScheduleUtils.updateScheduleJob(scheduler, updated);
        return updated;
    }

    /**
     * 删除任务
     *
     * @param id ID
     * @return 被删除的任务
     */
    public Job delete(Long id) {
        Job job = getOne(id);
        ScheduleUtils.deleteScheduleJob(scheduler, id);
        return delete(job);
    }

    /**
     * 切换任务状态
     *
     * @param id ID
     * @return 更新后的任务
     */
    public Job toggle(Long id) {
        Job job = getOne(id);
        if (job.enableState == EnableState.启用) {
            job.enableState = EnableState.停用;
            job = save(job);
            ScheduleUtils.pauseScheduleJob(scheduler, job.id);
        } else if (job.enableState == EnableState.停用) {
            job.enableState = EnableState.启用;
            job = save(job);
            ScheduleUtils.resumeScheduleJob(scheduler, job.id);
        }
        return job;
    }

    /**
     * 触发任务
     *
     * @param userDetails 操作用户
     * @param id          ID
     * @return 是否触发成功
     */
    public boolean trigger(UserDetailsImpl userDetails, Long id) {
        Job job = getOne(id);
        return ScheduleUtils.triggerScheduleJob(scheduler, job, userDetails.name + ":" + userDetails.username);
    }

    /**
     * 查询任务执行进度
     *
     * @param progressKeys 进度Key集
     * @return 任务执行进度集合 [key, progress]
     */
    public Map<String, Double> progress(String[] progressKeys) {
        Map<String, Double> map = new HashMap<>(20);
        for (String progressKey : progressKeys) {
            map.put(progressKey, ScheduleUtils.PROGRESS_PERCENTAGE.get(progressKey));
        }
        return map;
    }

    /**
     * 分页查询任务执行日志
     *
     * @param query    查询表单
     * @param pageable 分页参数
     * @return 分页数据
     */
    public Page<JobLog> pageLog(JobLogQuery query, Pageable pageable) {
        return jobLogRepo.page(query, pageable);
    }

    /**
     * 新建任务执行记录
     *
     * @param jobLog 任务执行记录
     */
    public JobLog createJobLog(JobLog jobLog) {
        return jobLogRepo.save(jobLog);
    }

}
