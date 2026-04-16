package cn.edu.zsc.scaffold.module.notice.api.rest;

import cn.edu.zsc.scaffold.exception.ApiException;
import cn.edu.zsc.scaffold.module.notice.domain.ValidateCode;
import cn.edu.zsc.scaffold.module.notice.service.ValidateCodeService;
import lombok.AllArgsConstructor;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import javax.servlet.http.HttpSession;
import java.time.LocalDateTime;

/**
 * 校验码Controller
 *
 * @author pengzheng
 */

@AllArgsConstructor
@RestController
@RequestMapping("api/rest/validate-code")
public class ValidateCodeController {

    private static final String SESSION_KEY_CODE_LOGIN = "SESSION_KEY_CODE_LOGIN";

    private final ValidateCodeService service;

    @PostMapping("/login")
    public LocalDateTime createLoginCode(HttpSession session, @RequestParam String mobile) {
        ValidateCode validateCodeExist = (ValidateCode) session.getAttribute(SESSION_KEY_CODE_LOGIN);
        if (validateCodeExist != null) {
            if (LocalDateTime.now().isBefore(validateCodeExist.expireTime)) {
                throw new ApiException("验证码发送频繁，请稍后再试！");
            }
        }
        ValidateCode validateCode = service.createLoginCode(mobile);
        session.setAttribute(SESSION_KEY_CODE_LOGIN, validateCode);
        return validateCode.expireTime;
    }
}

