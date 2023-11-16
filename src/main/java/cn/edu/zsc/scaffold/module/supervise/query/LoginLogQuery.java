package cn.edu.zsc.scaffold.module.supervise.query;

import cn.edu.zsc.scaffold.module.supervise.domain.LoginLog;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.format.annotation.DateTimeFormat;

import java.time.LocalDateTime;

/**
 * 登录日志Query
 *
 * @author pengzheng
 */
@Data
@AllArgsConstructor
@NoArgsConstructor
public class LoginLogQuery {

    /**
     * 用户名或真实姓名，用户名准确查询，姓名模糊查询
     */
    public String name;

    /**
     * 部门名称
     */
    public String deptName;

    /**
     * 登录IP
     */
    public String ip;

    /**
     * 登录时间开始
     */
    @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME)
    public LocalDateTime loginTimeBegin;

    /**
     * 登录时间结束
     */
    @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME)
    public LocalDateTime loginTimeEnd;

    /**
     * 登录结果
     */
    public LoginLog.Result result;

}
