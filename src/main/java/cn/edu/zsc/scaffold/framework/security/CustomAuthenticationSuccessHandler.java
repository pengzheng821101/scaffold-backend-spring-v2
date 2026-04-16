package cn.edu.zsc.scaffold.framework.security;

import cn.edu.zsc.scaffold.module.supervise.domain.LoginLog;
import cn.edu.zsc.scaffold.module.supervise.domain.OnlineUser;
import cn.edu.zsc.scaffold.module.supervise.service.LoginLogService;
import cn.edu.zsc.scaffold.module.supervise.service.OnlineUserService;
import cn.edu.zsc.scaffold.module.system.domain.User;
import cn.edu.zsc.scaffold.module.system.service.UserService;
import eu.bitwalker.useragentutils.UserAgent;
import lombok.AllArgsConstructor;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.web.authentication.AuthenticationSuccessHandler;
import org.springframework.stereotype.Component;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.time.LocalDateTime;

/**
 * @author pengzheng
 */
@AllArgsConstructor
@Component
public class CustomAuthenticationSuccessHandler implements AuthenticationSuccessHandler {

    private final OnlineUserService onlineUserService;
    private final UserService userService;
    private final LoginLogService loginLogService;

    @Override
    public void onAuthenticationSuccess(HttpServletRequest request, HttpServletResponse response, Authentication authentication) {
        Object principal = SecurityContextHolder.getContext().getAuthentication().getPrincipal();
        String sessionId = request.getRequestedSessionId();
        String remoteAddr = request.getRemoteAddr();
        User user = userService.getOne(((UserDetailsImpl) principal).getId());
        String agent = request.getHeader("User-Agent");
        UserAgent userAgent = new UserAgent(agent);
        OnlineUser onlineUser = onlineUserService.create(
            sessionId,
            user.username,
            user.name,
            user.identity.dept.name,
            remoteAddr,
            userAgent.getBrowser().getName(),
            userAgent.getOperatingSystem().getName(),
            LocalDateTime.now()
        );
        loginLogService.create(onlineUser.username, onlineUser.name, onlineUser.deptName,
            onlineUser.ip, onlineUser.browser, onlineUser.os,
            onlineUser.loginTime, LoginLog.Result.登陆成功);
    }

}
