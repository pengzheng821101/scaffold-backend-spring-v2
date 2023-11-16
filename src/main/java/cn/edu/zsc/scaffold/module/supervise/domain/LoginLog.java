package cn.edu.zsc.scaffold.module.supervise.domain;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import javax.persistence.*;
import java.time.LocalDateTime;

/**
 * 登录日志
 *
 * @author pengzheng
 */
@Setter
@Getter
@AllArgsConstructor
@NoArgsConstructor
@Entity
@Table(indexes = @Index(columnList = "loginTime DESC"))
public class LoginLog {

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
     * 用户IP地址
     */
    public String ip;

    /**
     * 用户浏览器
     */
    public String browser;

    /**
     * 用户操作系统
     */
    public String os;

    /**
     * 用户登录时间
     */
    public LocalDateTime loginTime;

    /**
     * 登录结果
     */
    @Column(nullable = false)
    @Enumerated(EnumType.STRING)
    public Result result = Result.登陆成功;

    /**
     * 枚举：登录结果
     */
    public enum Result {
        登陆成功,
        密码错误,
        验证码错误
    }

}
