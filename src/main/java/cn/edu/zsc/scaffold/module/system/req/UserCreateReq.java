package cn.edu.zsc.scaffold.module.system.req;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import javax.validation.constraints.Email;
import javax.validation.constraints.NotBlank;
import javax.validation.constraints.NotEmpty;
import javax.validation.constraints.Pattern;
import java.util.Set;

/**
 * 用户新建Req
 *
 * @author pengzheng
 */
@Data
@AllArgsConstructor
@NoArgsConstructor
public class UserCreateReq {

    /**
     * 用户名，工号
     */
    @NotBlank(message = "用户名/工号不能为空")
    public String username;

    /**
     * 用户姓名
     */
    @NotBlank(message = "用户姓名不能为空")
    public String name;

    /**
     * 密码
     */
    @NotBlank(message = "密码不能为空")
    public String password;

    /**
     * 手机号
     */
    @Pattern(regexp = "^1[34578]\\d{9}$", message = "手机号格式不对")
    @NotBlank(message = "手机号不能为空")
    public String phone;

    /**
     * 邮箱
     */
    @Email(message = "电子邮箱格式不对")
    public String email;

    /**
     * 头像附件ID
     */
    public String avatar;

    /**
     * 用户身份集合
     */
    @NotEmpty(message = "用户身份集合不能为空")
    public Set<IdentityReq> identities;

    /**
     * 备注说明
     */
    public String remark;

}
