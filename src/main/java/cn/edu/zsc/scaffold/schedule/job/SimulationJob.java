package cn.edu.zsc.scaffold.schedule.job;

import cn.edu.zsc.scaffold.schedule.ScheduleUtils;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Component;

/**
 * 测试模拟任务
 *
 * @author pengzheng
 */
@Component
public class SimulationJob {

    private static final Logger log = LoggerFactory.getLogger(SimulationJob.class);

    public void log() throws Exception {
        // progressKey取名规则：对象名称-方法名称
        final String progressKey = "simulationJob-log";
        ScheduleUtils.PROGRESS_PERCENTAGE.put(progressKey, 0.0);
        log.warn("simulation log job start...");
        Thread.sleep(100);
        ScheduleUtils.PROGRESS_PERCENTAGE.put(progressKey, 20.0);
        Thread.sleep(100);
        ScheduleUtils.PROGRESS_PERCENTAGE.put(progressKey, 40.0);
        Thread.sleep(100);
        ScheduleUtils.PROGRESS_PERCENTAGE.put(progressKey, 60.0);
        Thread.sleep(100);
        ScheduleUtils.PROGRESS_PERCENTAGE.put(progressKey, 80.0);
        Thread.sleep(100);
        ScheduleUtils.PROGRESS_PERCENTAGE.put(progressKey, 100.0);
        Thread.sleep(100);
        log.warn("simulation log job end...");
        ScheduleUtils.PROGRESS_PERCENTAGE.remove(progressKey);
    }

    public void log2() throws Exception {
        // progressKey取名规则：对象名称-方法名称
        final String progressKey = "simulationJob-log2";
        ScheduleUtils.PROGRESS_PERCENTAGE.put(progressKey, 0.0);
        log.warn("simulation log2 job start...");
        Thread.sleep(1000);
        ScheduleUtils.PROGRESS_PERCENTAGE.put(progressKey, 20.0);
        Thread.sleep(1000);
        ScheduleUtils.PROGRESS_PERCENTAGE.put(progressKey, 40.0);
        Thread.sleep(1000);
        ScheduleUtils.PROGRESS_PERCENTAGE.put(progressKey, 60.0);
        Thread.sleep(1000);
        ScheduleUtils.PROGRESS_PERCENTAGE.put(progressKey, 80.0);
        Thread.sleep(1000);
        ScheduleUtils.PROGRESS_PERCENTAGE.put(progressKey, 100.0);
        Thread.sleep(100);
        log.warn("simulation log2 job end...");
        ScheduleUtils.PROGRESS_PERCENTAGE.remove(progressKey);
    }
}
