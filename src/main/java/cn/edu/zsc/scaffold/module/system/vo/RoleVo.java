package cn.edu.zsc.scaffold.module.system.vo;

import cn.edu.zsc.scaffold.module.common.domain.EnableState;
import cn.edu.zsc.scaffold.module.common.vo.BaseVo;
import cn.edu.zsc.scaffold.module.system.domain.Authority;
import cn.edu.zsc.scaffold.module.system.domain.Dept;
import cn.edu.zsc.scaffold.module.system.domain.Role;
import lombok.Setter;
import org.springframework.beans.BeanUtils;

import java.util.Set;

/**
 * 组织部门
 *
 * @author pengzheng
 */
@Setter
public class RoleVo extends BaseVo {

    /**
     * 名称，系统内置角色的名称和类型一致
     */
    public String name;

    /**
     * 角色类型，除自定义之外，都是系统内置角色
     */
    public Role.Type type = Role.Type.自定义;

    /**
     * 数据访问范围
     */
    public Role.DataScope dataScope = Role.DataScope.个人;

    /**
     * 启用状态
     */
    public EnableState enableState = EnableState.启用;

    /**
     * 所属部门类型
     */
    public Dept.Type deptType = Dept.Type.其它;

    /**
     * 权限集合
     */
    public Set<Authority> authorities;

    /**
     * 备注说明
     */
    public String remark;

    public static RoleVo from(Role domain) {
        RoleVo vo = new RoleVo();
        BeanUtils.copyProperties(domain, vo);
        return vo;
    }
}
