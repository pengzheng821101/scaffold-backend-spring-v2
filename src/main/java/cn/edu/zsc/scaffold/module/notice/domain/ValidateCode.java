package cn.edu.zsc.scaffold.module.notice.domain;

import lombok.Data;

import java.time.LocalDateTime;

/**
 * 校验码
 *
 * @author pengzheng
 */
@Data
public class ValidateCode {

    public String code;

    public LocalDateTime expireTime;

    public ValidateCode(String code, int expireIn) {
        this.code = code;
        this.expireTime = LocalDateTime.now().plusSeconds(expireIn);
    }

    public ValidateCode(String code, LocalDateTime expireTime) {
        this.code = code;
        this.expireTime = expireTime;
    }

    public boolean expired() {
        return LocalDateTime.now().isAfter(getExpireTime());
    }
}
