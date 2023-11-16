package cn.edu.zsc.scaffold.module.supervise.service;

import cn.edu.zsc.scaffold.exception.ApiException;
import cn.edu.zsc.scaffold.framework.security.UserDetailsImpl;
import cn.edu.zsc.scaffold.module.supervise.domain.OnlineUser;
import cn.edu.zsc.scaffold.module.supervise.query.OnlineUserQuery;
import cn.edu.zsc.scaffold.module.supervise.repo.OnlineUserRepo;
import lombok.AllArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.security.core.session.SessionInformation;
import org.springframework.security.core.session.SessionRegistry;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.LinkedList;
import java.util.List;
import java.util.stream.Collectors;

/**
 * 在线用户Service
 *
 * @author penghzeng
 */
@AllArgsConstructor
@Service
@Transactional(rollbackFor = Exception.class)
public class OnlineUserService {

    private final OnlineUserRepo repo;
    private final SessionRegistry sessionRegistry;

    /**
     * 删除不在线的用户
     */
    private void removeNotOnlineUser() {
        List<String> sessionIds = new LinkedList<>();
        sessionRegistry.getAllPrincipals().stream()
            .map((principal) -> sessionRegistry.getAllSessions(principal, false))
            .flatMap(List::stream)
            .map(SessionInformation::getSessionId)
            .forEach(sessionIds::add);
        List<String> removeSessionIds = findAllSessionId().stream().filter((sessionId) -> !sessionIds.contains(sessionId)).collect(Collectors.toList());
        repo.deleteAllBySessionIdIn(removeSessionIds);
    }

    /**
     * 返回所有在线用户的sessionId
     *
     * @return 在线用户的sessionId列表
     */
    private List<String> findAllSessionId() {
        return repo.findAll().stream().map(OnlineUser::getSessionId).collect(Collectors.toList());
    }

    /**
     * 根据用户名查找在线用户
     *
     * @param username 用户名
     * @return 在线用户
     */
    public OnlineUser findByUsername(String username) {
        return repo.findByUsername(username).orElseThrow(() -> new ApiException("在线用户不存在"));
    }

    /**
     * 分页查询
     *
     * @param query    查询表单
     * @param pageable 分页参数
     * @return 分页数据
     */
    public Page<OnlineUser> page(OnlineUserQuery query, Pageable pageable) {
        removeNotOnlineUser();
        return repo.page(query, pageable);
    }

    /**
     * 创建在线用户
     *
     * @param sessionId 会话ID
     * @param username  用户名
     * @param name      用户姓名
     * @param deptName  部门名称
     * @param ip        ip地址
     * @param browser   浏览器
     * @param os        操作系统
     * @param loginTime 登录时间
     * @return 新建的在线用户
     */
    public OnlineUser create(String sessionId, String username, String name, String deptName,
                             String ip, String browser, String os, LocalDateTime loginTime) {
        OnlineUser onlineUser = new OnlineUser(sessionId, username, name, deptName, ip, browser, os, loginTime);
        return repo.save(onlineUser);
    }

    /**
     * 强退在线用户
     *
     * @param username 用户名
     * @return 被强退的在线用户
     */
    public OnlineUser forceLogout(String username) {
        removeNotOnlineUser();
        OnlineUser onlineUser = findByUsername(username);
        sessionRegistry.getAllPrincipals().stream()
            .map(principal -> (UserDetailsImpl) principal)
            .filter(userDetails -> userDetails.getUsername().equals(username))
            .map((principal) -> sessionRegistry.getAllSessions(principal, false))
            .flatMap(List::stream)
            .forEach(SessionInformation::expireNow);
        return onlineUser;
    }


}
