package cn.edu.zsc.scaffold.module.system.api.rest;

import cn.edu.zsc.scaffold.framework.security.UserDetailsImpl;
import cn.edu.zsc.scaffold.module.system.req.IdentityReq;
import cn.edu.zsc.scaffold.module.system.req.SelfUpdatePasswordReq;
import cn.edu.zsc.scaffold.module.system.req.SelfUpdateReq;
import cn.edu.zsc.scaffold.module.system.service.SelfService;
import cn.edu.zsc.scaffold.module.system.vo.UserVo;
import lombok.AllArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.web.csrf.CsrfToken;
import org.springframework.web.bind.annotation.*;

import javax.servlet.http.HttpSession;
import javax.validation.Valid;
import java.util.LinkedHashMap;
import java.util.Map;

/**
 * 用户自己Controller
 *
 * @author pengzheng
 */
@Slf4j
@AllArgsConstructor
@RestController
@RequestMapping("api/rest/self")
public class SelfController {

    private final SelfService service;

    /**
     * 登录前，获取csrfToken信息
     * 登录成功后，获取principal和csrfToken信息
     *
     * @param principal 认证主体
     * @param csrfToken csrf令牌
     * @return 包含csrf令牌和登录用户的认证主体信息
     */
    @GetMapping("token")
    public Map<String, Object> token(
            @AuthenticationPrincipal Object principal,
            HttpSession session,
            CsrfToken csrfToken
    ) {
        Map<String, Object> map = new LinkedHashMap<>();
        map.put("me", principal);
        map.put("timeout", session.getMaxInactiveInterval());
        map.put("csrf", csrfToken);
        return map;
    }

    /**
     * 用户获取自己的详细信息
     *
     * @param userDetails 操作用户
     * @return 用户信息
     */
    @GetMapping
    public UserVo detail(
            @AuthenticationPrincipal UserDetailsImpl userDetails
    ) {
        return UserVo.from(service.detail(userDetails));
    }

    /**
     * 用户更新自己的信息
     *
     * @param userDetails 操作用户
     * @param req         表单数据
     * @return 更新后的用户信息
     */
    @PatchMapping
    public UserVo update(
            @AuthenticationPrincipal UserDetailsImpl userDetails,
            @RequestBody @Valid SelfUpdateReq req
    ) {
        return UserVo.from(service.update(userDetails, req));
    }

    /**
     * 用户更新自己的密码
     *
     * @param userDetails 操作用户Ò
     * @param req         表单数据
     */
    @PatchMapping("update-password")
    public void updatePassword(
            @AuthenticationPrincipal UserDetailsImpl userDetails,
            @RequestBody @Valid SelfUpdatePasswordReq req
    ) {
        service.updatePassword(userDetails, req);
    }

    /**
     * 用户切换自己的身份
     *
     * @param userDetails 操作用户
     * @param csrfToken   csrf令牌
     * @param req         表单数据
     * @return 更新后的用户身份信息，包括：userDetails、csrfToken、user
     */
    @PatchMapping("switch-identity")
    public Map<String, Object> switchIdentity(
            @AuthenticationPrincipal UserDetailsImpl userDetails,
            CsrfToken csrfToken,
            @RequestBody @Valid IdentityReq req
    ) {
        service.switchIdentity(userDetails, req);
        Map<String, Object> map = new LinkedHashMap<>();
        map.put("me", userDetails);
        map.put("csrf", csrfToken);
        return map;
    }

}
