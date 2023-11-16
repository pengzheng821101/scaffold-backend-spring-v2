package cn.edu.zsc.scaffold.module.supervise.query;

import cn.edu.zsc.scaffold.framework.log.Log;
import cn.edu.zsc.scaffold.module.supervise.domain.OperateLog;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.format.annotation.DateTimeFormat;

import javax.persistence.EnumType;
import javax.persistence.Enumerated;
import java.time.LocalDateTime;

/**
 * 操作日志Query
 *
 * @author pengzheng
 */
@Data
@AllArgsConstructor
@NoArgsConstructor
public class OperateLogQuery {

    /**
     * 用户名或真实姓名，用户名准确查询，姓名模糊查询
     */
    public String name;

    /**
     * 部门名称
     */
    public String deptName;

    /**
     * 功能模块
     */
    public String module;

    /**
     * 操作类型
     */
    @Enumerated(EnumType.STRING)
    public Log.Action action;

    /**
     * 操作结果
     */
    @Enumerated(EnumType.STRING)
    public OperateLog.Result result;

    /**
     * 操作时间开始
     */
    @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME)
    public LocalDateTime operateTimeBegin;

    /**
     * 操作时间结束
     */
    @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME)
    public LocalDateTime operateTimeEnd;

}
