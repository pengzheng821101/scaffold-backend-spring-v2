package cn.edu.zsc.scaffold.module.supervise.service;

import cn.edu.zsc.scaffold.module.common.service.BaseService;
import cn.edu.zsc.scaffold.module.supervise.domain.LoginLog;
import cn.edu.zsc.scaffold.module.supervise.query.LoginLogQuery;
import cn.edu.zsc.scaffold.module.supervise.repo.LoginLogRepo;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;


/**
 * 登录日志Service
 *
 * @author pengzheng
 */
@Service
public class LoginLogService extends BaseService<LoginLog, Long, LoginLogRepo> {

    public LoginLogService(LoginLogRepo repo) {
        this.repo = repo;
    }

    /**
     * 分页查询
     *
     * @param query    查询表单
     * @param pageable 分页参数
     * @return 分页数据
     */
    public Page<LoginLog> page(LoginLogQuery query, Pageable pageable) {
        return repo.page(query, pageable);
    }

    /**
     * 新建登录日志
     *
     * @param username  用户名
     * @param realName  真实姓名
     * @param deptName  部门名称
     * @param ip        IP地址
     * @param browser   浏览器
     * @param os        操作系统
     * @param loginTime 登录时间
     * @param result    登录结果
     */
    public LoginLog create(String username, String realName, String deptName,
                           String ip, String browser, String os,
                           LocalDateTime loginTime, LoginLog.Result result) {
        LoginLog loginLog = new LoginLog(-1L, username, realName, deptName,
            ip, browser, os, loginTime, result);
        return repo.save(loginLog);
    }

}
