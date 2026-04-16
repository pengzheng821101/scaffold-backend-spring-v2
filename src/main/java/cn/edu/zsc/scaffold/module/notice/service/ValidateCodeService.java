package cn.edu.zsc.scaffold.module.notice.service;

import cn.edu.zsc.scaffold.exception.ApiException;
import cn.edu.zsc.scaffold.exception.ConstraintException;
import cn.edu.zsc.scaffold.exception.NotExistException;
import cn.edu.zsc.scaffold.exception.StateException;
import cn.edu.zsc.scaffold.module.common.domain.EnableState;
import cn.edu.zsc.scaffold.module.notice.domain.MessagePayload;
import cn.edu.zsc.scaffold.module.notice.domain.MessageType;
import cn.edu.zsc.scaffold.module.notice.domain.ValidateCode;
import cn.edu.zsc.scaffold.module.notice.repo.SmsLogRepo;
import cn.edu.zsc.scaffold.module.system.domain.User;
import cn.edu.zsc.scaffold.module.system.repo.UserRepo;
import lombok.AllArgsConstructor;
import org.apache.commons.lang3.RandomStringUtils;
import org.apache.commons.lang3.StringUtils;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.time.LocalTime;

/**
 * 校验码Controller
 *
 * @author pengzheng
 */
@AllArgsConstructor
@Service
public class ValidateCodeService {


    private static final String REG_PHONE = "^1\\d{10}$";
    public final int SMS_RANDOM_SIZE = 6; // 短信验证码长度默认6
    public final int SMS_EXPIRE_SECOND = 300; // 默认300秒
    public final int SMS_CODE_LIMIT = 5;
    private final UserRepo userRepo;
    private final UserMessageService sysMessageService;
    private final SmsLogRepo smsLogRepo;

    public ValidateCode createLoginCode(String mobile) {
        // 判断是否存在该邮箱的合法用户
        User user = userRepo.findByPhone(mobile).orElse(null);
        if (user == null) {
            throw new NotExistException("不存在该手机号码的用户，请检查手机号码是否正确！");
        }
        if (StringUtils.isEmpty(user.phone) || !user.phone.matches(REG_PHONE)) {
            throw new ConstraintException("不是一个合规的手机号码，请检查手机号码是否正确！");
        }
        if (user.enableState == EnableState.停用) {
            throw new StateException("该用户已被停用，无法登录使用系统!");
        }
        long count = smsLogRepo.countByPhoneAndTypeAndSendTimeBetween(mobile, MessageType.短信验证码,
            LocalDateTime.now().with(LocalTime.MIN), LocalDateTime.now().with(LocalTime.MAX));
        if (count > SMS_CODE_LIMIT) {
            throw new ApiException("当前手机号本日内发送验证码数量已超限制!");
        }
        String code = RandomStringUtils.randomNumeric(SMS_RANDOM_SIZE);
        ValidateCode validateCode = new ValidateCode(code, SMS_EXPIRE_SECOND);
        sysMessageService.createBySystem(user, new MessagePayload.ValildteCode(code));
        return validateCode;
    }
}
