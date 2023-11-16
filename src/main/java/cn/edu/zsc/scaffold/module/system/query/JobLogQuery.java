package cn.edu.zsc.scaffold.module.system.query;

import cn.edu.zsc.scaffold.module.system.domain.JobLog;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.format.annotation.DateTimeFormat;

import java.time.LocalDateTime;

/**
 * 调度任务日志Query
 *
 * @author pengzheng
 */
@Data
@AllArgsConstructor
@NoArgsConstructor
public class JobLogQuery {

    /**
     * 调度任务ID
     */
    public Long jobId;

    /**
     * 名称，模糊查询
     */
    public String jobName;

    /**
     * 类型，模糊查询
     */
    public String jobType;

    /**
     * 执行结果
     */
    public JobLog.Result result;

    /**
     * 任务开始时间启始
     */
    @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME)
    public LocalDateTime startTimeBegin;

    /**
     * 任务开始时间结束
     */
    @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME)
    public LocalDateTime startTimeEnd;
}
