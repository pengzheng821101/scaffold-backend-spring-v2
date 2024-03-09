package cn.edu.zsc.scaffold.module.system.domain;

import org.springframework.security.core.GrantedAuthority;

/**
 * 操作权限
 *
 * @author pengzheng
 */
public enum Authority implements GrantedAuthority {

    /**
     * 部门管理
     */
    DEPT_QUERY,
    DEPT_CREATE,
    DEPT_UPDATE,
    DEPT_DELETE,

    /**
     * 角色管理
     */
    ROLE_QUERY,
    ROLE_CREATE,
    ROLE_UPDATE,
    ROLE_DELETE,

    /**
     * 用户管理
     */
    USER_QUERY,
    USER_CREATE,
    USER_UPDATE,
    USER_DELETE,

    /**
     * 定时任务管理
     */
    JOB_QUERY,
    JOB_CREATE,
    JOB_UPDATE,
    JOB_TRIGGER,
    JOB_DELETE,
    JOB_LOG_QUERY,

    /**
     * 在线用户管理
     */
    ONLINE_USER_QUERY,
    ONLINE_USER_DELETE,

    /**
     * 登录日志管理
     */
    LOGIN_LOG_QUERY,

    /**
     * 操作日志管理
     */
    OPERATE_LOG_QUERY,

    /**
     * 系统监控管理
     */
    MONITOR_QUERY,

    /**
     * 系统公告
     */
    BULLETIN_QUERY,
    BULLETIN_CREATE,
    BULLETIN_UPDATE,
    BULLETIN_PUBLISH,
    BULLETIN_CLOSE,
    BULLETIN_DELETE,

    /**
     * 系统消息
     */
    MESSAGE_SETTING_QUERY,
    MESSAGE_SETTING_UPDATE,
    MESSAGE_SETTING_TOGGLE,
    MESSAGE_QUERY,
    MESSAGE_CREATE,
    MESSAGE_SETTING;

    @Override
    public String getAuthority() {
        return name();
    }
}
