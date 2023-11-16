package cn.edu.zsc.scaffold.module.system.query;

import cn.edu.zsc.scaffold.module.common.domain.EnableState;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.Set;

/**
 * 用户Query
 *
 * @author pengzheng
 */
@Data
@AllArgsConstructor
@NoArgsConstructor
public class UserQuery {

    /**
     * 用户名、员工编号
     */
    public String username;

    /**
     * 姓名，模糊查询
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
     * 启用状态
     */
    public EnableState enableState;

    /**
     * 角色集合
     */
    public Set<Long> roleIds;

    /**
     * 部门集合
     */
    public Set<String> deptIds;

}
