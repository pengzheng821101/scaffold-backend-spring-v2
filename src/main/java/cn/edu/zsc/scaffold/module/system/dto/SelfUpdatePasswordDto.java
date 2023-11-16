package cn.edu.zsc.scaffold.module.system.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import javax.validation.constraints.NotBlank;

/**
 * 用户更新自己密码Dto
 *
 * @author pengzheng
 */
@Data
@AllArgsConstructor
@NoArgsConstructor
public class SelfUpdatePasswordDto {

    /**
     * 旧密码
     */
    @NotBlank(message = "旧密码不能为空")
    public String oldPassword;

    /**
     * 新密码
     */
    @NotBlank(message = "新密码不能为空")
    public String password;

    /**
     * 确认密码
     */
    @NotBlank(message = "确认密码不能为空")
    public String passwordRepeat;

}
