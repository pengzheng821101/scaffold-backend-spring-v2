package cn.edu.zsc.scaffold.module.supervise.domain;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import javax.persistence.Entity;
import javax.persistence.Id;
import java.io.Serializable;
import java.time.LocalDateTime;

/**
 * 在线用户
 *
 * @author pengzheng
 */
@Setter
@Getter
@AllArgsConstructor
@NoArgsConstructor
@Entity
public class OnlineUser implements Serializable {

    /**
     * 会话ID
     */
    @Id
    public String sessionId;

    /**
     * 用户名、员工编号
     */
    public String username;

    /**
     * 姓名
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

}
