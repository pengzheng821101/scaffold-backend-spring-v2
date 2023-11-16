package cn.edu.zsc.scaffold.module.supervise.domain;

import cn.edu.zsc.scaffold.framework.log.Log;
import lombok.Getter;
import lombok.Setter;

import javax.persistence.*;
import java.time.LocalDateTime;

/**
 * 操作日志
 *
 * @author pengzheng
 */
@Setter
@Getter
@Entity
@Table(indexes = {@Index(columnList = "result, operateTime DESC"), @Index(columnList = "result, module") })
public class OperateLog {

    /**
     * 自增主键
     */
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    public Long id = -1L;

    /**
     * 用户名
     */
    public String username;

    /**
     * 用户姓名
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
    @Column(nullable = false)
    @Enumerated(EnumType.STRING)
    public Log.Action action = Log.Action.其他;

    /**
     * 操作结果
     */
    @Column(nullable = false)
    @Enumerated(EnumType.STRING)
    public Result result = Result.成功;

    /**
     * 接口方法
     */
    public String method;

    /**
     * 接口地址
     */
    public String url;

    /**
     * 操作时间
     */
    public LocalDateTime operateTime;

    /**
     * 请求参数
     */
    @Lob
    public String params;

    /**
     * 异常消息
     */
    @Lob
    public String message;

    public enum Result {
        成功,
        失败
    }

}
