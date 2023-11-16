package cn.edu.zsc.scaffold.module.system.vo;

import capital.scalable.restdocs.jackson.RestdocsNotExpanded;
import cn.edu.zsc.scaffold.module.common.domain.EnableState;
import cn.edu.zsc.scaffold.module.common.vo.BaseVo;
import cn.edu.zsc.scaffold.module.system.domain.Identity;
import cn.edu.zsc.scaffold.module.system.domain.User;
import lombok.Setter;
import org.springframework.beans.BeanUtils;

import java.util.Set;

/**
 * 用户Vo
 *
 * @author pengzheng
 */
@Setter
public class UserVo extends BaseVo {

    /**
     * 用户名、员工编号
     * 本系统使用手机号码登录，此字段暂时不用，可使其和默认等于手机号码
     */
    public String username;

    /**
     * 姓名
     */
    public String name;

    /**
     * 手机号码
     */
    public String phone;

    /**
     * 电子邮件
     */
    public String email;

    /**
     * 头像图片链接
     */
    public String avatar;

    /**
     * 启用状态
     */
    public EnableState enableState;

    /**
     * 当前的身份
     */
    @RestdocsNotExpanded
    public Identity identity;

    /**
     * 拥有的身份
     */
    @RestdocsNotExpanded
    public Set<Identity> identities;

    public static UserVo from(User domain) {
        UserVo vo = new UserVo();
        BeanUtils.copyProperties(domain, vo);
        return vo;
    }

}

