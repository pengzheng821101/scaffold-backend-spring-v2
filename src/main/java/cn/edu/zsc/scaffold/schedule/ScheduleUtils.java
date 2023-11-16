package cn.edu.zsc.scaffold.schedule;

import cn.edu.zsc.scaffold.module.common.domain.EnableState;
import cn.edu.zsc.scaffold.module.system.domain.Job;
import org.quartz.*;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.util.concurrent.ConcurrentHashMap;

/**
 * 定时任务工具类
 *
 * @author pengzheng
 */
public class ScheduleUtils {
    public static final ConcurrentHashMap<String, Double> PROGRESS_PERCENTAGE = new ConcurrentHashMap<>();
    static final String TASK_PROPERTIES = "__TASK_PROPERTIES__";
    static final String TASK_EXECUTOR = "__TASK_EXECUTOR__";
    private static final Logger log = LoggerFactory.getLogger(ScheduleUtils.class);
    private static final String TASK_CLASS_NAME = "__TASK_CLASS_NAME__";

    private static TriggerKey getTriggerKey(Long jobId) {
        return TriggerKey.triggerKey(TASK_CLASS_NAME + jobId);
    }

    private static JobKey getJobKey(Long jobId) {
        return JobKey.jobKey(TASK_CLASS_NAME + jobId);
    }

    public static CronTrigger getCronTrigger(Scheduler scheduler, Long jobId) {
        try {
            return (CronTrigger) scheduler.getTrigger(getTriggerKey(jobId));
        } catch (SchedulerException e) {
            log.error("获取触发器异常：", e);
        }
        return null;
    }

    /**
     * 创建调度任务
     */
    public static void createScheduleJob(Scheduler scheduler, Job job) {
        try {
            // 构建job信息
            JobDetail jobDetail = JobBuilder.newJob(ScheduleJob.class).withIdentity(getJobKey(job.id)).build();
            // 表达式调度构建器
            CronScheduleBuilder cronScheduleBuilder = CronScheduleBuilder.cronSchedule(job.cron);
            // 按新的cronExpression表达式构建一个新的trigger
            CronTrigger trigger = TriggerBuilder.newTrigger().withIdentity(getTriggerKey(job.id)).withSchedule(cronScheduleBuilder).build();
            // 放入参数，运行时的方法可以获取
            jobDetail.getJobDataMap().put(TASK_PROPERTIES, job);
            scheduler.scheduleJob(jobDetail, trigger);
            log.warn("创建调度任务");
            log.warn(job.toString());
            log.warn(jobDetail.toString());
            // 暂停任务
            if (job.getEnableState() == EnableState.停用) {
                pauseScheduleJob(scheduler, job.getId());
            }
        } catch (SchedulerException e) {
            log.error("创建调度任务异常：", e);
        }
    }

    /**
     * 更新调度任务
     */
    public static void updateScheduleJob(Scheduler scheduler, Job job) {
        try {
            TriggerKey triggerKey = getTriggerKey(job.id);
            // 表达式调度构建器
            CronScheduleBuilder cronScheduleBuilder = CronScheduleBuilder.cronSchedule(job.cron);
            CronTrigger trigger = getCronTrigger(scheduler, job.id);
            // 按新的cronExpression表达式重新构建trigger
            if (trigger == null) {
                return;
            }
            trigger = trigger.getTriggerBuilder().withIdentity(triggerKey).withSchedule(cronScheduleBuilder).build();
            // 参数
            trigger.getJobDataMap().put(TASK_PROPERTIES, job);
            scheduler.rescheduleJob(triggerKey, trigger);
            // 暂停任务
            if (job.enableState == EnableState.停用) {
                pauseScheduleJob(scheduler, job.id);
            }
        } catch (SchedulerException e) {
            log.error("更新调度任务异常：", e);
        }
    }

    /**
     * 删除调度任务
     */
    public static void deleteScheduleJob(Scheduler scheduler, Long jobId) {
        try {
            scheduler.deleteJob(getJobKey(jobId));
        } catch (SchedulerException e) {
            log.error("删除调度任务异常：", e);
        }
    }

    /**
     * 暂停调度任务
     */
    public static void pauseScheduleJob(Scheduler scheduler, Long jobId) {
        try {
            scheduler.pauseJob(getJobKey(jobId));
        } catch (SchedulerException e) {
            log.error("暂停调度任务异常：", e);
        }
    }

    /**
     * 取消调度任务
     */
    public static void resumeScheduleJob(Scheduler scheduler, Long jobId) {
        try {
            scheduler.resumeJob(getJobKey(jobId));
        } catch (SchedulerException e) {
            log.error("取消调度任务异常：", e);
        }
    }

    /**
     * 触发调度任务
     */
    public static boolean triggerScheduleJob(Scheduler scheduler, Job job, String executor) {
        boolean result = true;
        try {
            JobDataMap dataMap = new JobDataMap();
            dataMap.put(TASK_PROPERTIES, job);
            dataMap.put(TASK_EXECUTOR, executor);
            scheduler.triggerJob(getJobKey(job.id), dataMap);
        } catch (SchedulerException e) {
            log.error("触发调度任务异常：", e);
            result = false;
        }
        return result;
    }

}
