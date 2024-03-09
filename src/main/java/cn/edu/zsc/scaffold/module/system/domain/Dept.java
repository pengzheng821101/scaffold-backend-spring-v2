package cn.edu.zsc.scaffold.module.system.domain;

import cn.edu.zsc.scaffold.module.common.domain.EnableState;
import cn.edu.zsc.scaffold.module.common.domain.TreeEntity;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import lombok.Getter;
import lombok.Setter;

import javax.persistence.*;

/**
 * 组织部门
 *
 * @author pengzheng
 */
@Setter
@Getter
@JsonIgnoreProperties({"parentId", "createAt", "updateAt", "type", "enableState", "principal", "phone", "remark"})
@Entity
@Table(indexes = @Index(columnList = "parentId"))
public class Dept extends TreeEntity {

    /**
     * 类型
     */
    @Column(nullable = false)
    @Enumerated(EnumType.STRING)
    public Type type = Type.其它;

    /**
     * 启用状态
     */
    @Column(nullable = false)
    @Enumerated(EnumType.STRING)
    public EnableState enableState = EnableState.启用;

    /**
     * 部门负责人
     */
    public String principal;

    /**
     * 联系电话
     */
    public String phone;

    /**
     * 备注说明
     */
    public String remark;

    /**
     * 部门类型
     */
    public enum Type {
        总公司,
        分公司,
        业务部门,
        其它
    }

    public Dept(String id, String parentId, String name, Type type, EnableState enableState, String principal, String phone, String remark) {
        super(id, parentId, name);
        this.type = type;
        this.enableState = enableState;
        this.principal = principal;
        this.phone = phone;
        this.remark = remark;
    }

    public Dept() {
    }
}
