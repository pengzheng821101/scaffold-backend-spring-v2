package cn.edu.zsc.scaffold.module.system.domain;

import cn.edu.zsc.scaffold.module.common.domain.BaseEntityBuilder;
import cn.edu.zsc.scaffold.module.common.domain.EnableState;

import java.util.HashSet;
import java.util.Set;

import static org.apache.commons.lang3.RandomStringUtils.randomAlphabetic;

/**
 * @author pengzheng
 */
public final class RoleBuilder extends BaseEntityBuilder {
    public String name;
    public Role.Type type = Role.Type.自定义;
    public Role.DataScope dataScope = Role.DataScope.个人;
    public EnableState enableState = EnableState.启用;
    public Dept.Type deptType = Dept.Type.分公司;
    public String remark;
    public Set<Authority> authorities;

    private RoleBuilder() {
        this.name = "系统管理员";
        this.remark = randomAlphabetic(5);
        this.authorities = new HashSet<>();
    }

    public static RoleBuilder aRole() {
        return new RoleBuilder();
    }

    public RoleBuilder name(String name) {
        this.name = name;
        return this;
    }

    public RoleBuilder type(Role.Type type) {
        this.type = type;
        return this;
    }

    public RoleBuilder dataScope(Role.DataScope dataScope) {
        this.dataScope = dataScope;
        return this;
    }

    public RoleBuilder enableState(EnableState enableState) {
        this.enableState = enableState;
        return this;
    }

    public RoleBuilder deptType(Dept.Type deptType) {
        this.deptType = deptType;
        return this;
    }

    public RoleBuilder authorities(Set<Authority> authorities) {
        this.authorities = authorities;
        return this;
    }

    public Role build() {
        Role role = new Role();
        role.setId(id);
        role.setRemark(remark);
        role.setCreateAt(createAt);
        role.setUpdateAt(updateAt);
        role.setName(name);
        role.setType(type);
        role.setDataScope(dataScope);
        role.setEnableState(enableState);
        role.setDeptType(deptType);
        role.setAuthorities(authorities);
        return role;
    }
}
