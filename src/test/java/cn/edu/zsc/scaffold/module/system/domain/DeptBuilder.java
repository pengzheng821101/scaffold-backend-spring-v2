package cn.edu.zsc.scaffold.module.system.domain;

import cn.edu.zsc.scaffold.module.common.domain.EnableState;
import cn.edu.zsc.scaffold.module.common.domain.TreeEntityBuilder;

import static org.apache.commons.lang3.RandomStringUtils.randomAlphabetic;
import static org.apache.commons.lang3.RandomStringUtils.randomAlphanumeric;

/**
 * @author pengzheng
 */
public final class DeptBuilder extends TreeEntityBuilder {
    public Dept.Type type = Dept.Type.其它;
    public EnableState enableState = EnableState.启用;
    public String principal;
    public String phone;
    public String remark;

    private DeptBuilder(String id, String parentId) {
        super(id, parentId);
        this.principal = randomAlphabetic(5);
        this.phone = "139" + randomAlphanumeric(8);
        this.remark = randomAlphabetic(5);
    }

    public static DeptBuilder aDept(String id, String parentId) {
        return new DeptBuilder(id, parentId);
    }

    public DeptBuilder name(String name) {
        this.name = name;
        return this;
    }

    public DeptBuilder type(Dept.Type type) {
        this.type = type;
        return this;
    }

    public DeptBuilder enableState(EnableState enableState) {
        this.enableState = enableState;
        return this;
    }

    public DeptBuilder principal(String principal) {
        this.principal = principal;
        return this;
    }

    public DeptBuilder phone(String phone) {
        this.phone = phone;
        return this;
    }

    public DeptBuilder remark(String remark) {
        this.remark = remark;
        return this;
    }

    public Dept build() {
        Dept dept = new Dept();
        dept.setId(id);
        dept.setParentId(parentId);
        dept.setName(name);
        dept.setCreateAt(createAt);
        dept.setUpdateAt(updateAt);
        dept.setType(type);
        dept.setEnableState(enableState);
        dept.setPrincipal(principal);
        dept.setPhone(phone);
        dept.setRemark(remark);
        return dept;
    }
}
