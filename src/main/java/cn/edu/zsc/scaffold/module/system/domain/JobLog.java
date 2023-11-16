package cn.edu.zsc.scaffold.module.system.domain;


import lombok.Getter;
import lombok.Setter;

import javax.persistence.*;
import java.time.LocalDateTime;

/**
 * 调度任务执行日志
 *
 * @author pengzheng
 */
@Setter
@Getter
@Entity
@Table(indexes = @Index(columnList = "startTime DESC"))
public class JobLog {

    /**
     * 自增主键
     */
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    public Long id = -1L;

    /**
     * 调度任务id
     */
    public Long jobId;

    /**
     * 调度任务名称
     */
    public String jobName;

    /**
     * 调度任务类型
     */
    public String jobType;

    /**
     * 调度任务对象名称
     */
    public String jobBeanName;

    /**
     * 调度任务对象方法名称
     */
    public String jobMethodName;

    /**
     * 调度任务对象方法参数
     */
    public String jobMethodParams;

    /**
     * 调度结果详情
     */
    public String message;

    /**
     * 任务调度执行结果
     */
    @Column(nullable = false)
    @Enumerated(EnumType.STRING)
    public Result result = Result.成功;

    /**
     * 任务开始执行时间
     */
    public LocalDateTime startTime;

    /**
     * 任务执行时长
     */
    public Long duration;

    /**
     * 任务调度者
     */
    public String executor = "SYSTEM";

    /**
     * 任务调度执行结果
     */
    public enum Result {
        成功,
        失败
    }
}
