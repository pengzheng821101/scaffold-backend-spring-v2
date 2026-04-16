package cn.edu.zsc.scaffold.module.system.req;

import cn.edu.zsc.scaffold.module.system.domain.Authority;
import cn.edu.zsc.scaffold.module.system.domain.Dept;
import cn.edu.zsc.scaffold.module.system.domain.Role;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import javax.validation.constraints.NotBlank;
import javax.validation.constraints.NotNull;
import java.util.Set;

/**
 * 角色Req
 *
 * @author pengzheng
 */
@Data
@AllArgsConstructor
@NoArgsConstructor
public class RoleReq {

    /**
     * 名称，只能设置系统自定义角色名称
     */
    @NotBlank(message = "名称不能为空")
    public String name;

    /**
     * 数据访问范围
     */
    @NotNull(message = "数据访问范围不能为空")
    public Role.DataScope dataScope;

    /**
     * 所属部门类型
     */
    @NotNull(message = "所属部门类型不能为空")
    public Dept.Type deptType;

    /**
     * 备注
     */
    public String remark;

    /**
     * 权限列表
     */
    public Set<Authority> authorities;

}
