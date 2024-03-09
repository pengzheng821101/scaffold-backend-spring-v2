package cn.edu.zsc.scaffold.module.system.domain;

import cn.edu.zsc.scaffold.module.common.domain.BaseEntity;
import cn.edu.zsc.scaffold.module.common.domain.EnableState;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import javax.persistence.*;
import java.util.Set;

/**
 * 角色
 *
 * @author pengzheng
 */
@AllArgsConstructor
@NoArgsConstructor
@Setter
@Getter
@JsonIgnoreProperties({"createAt", "updateAt", "type", "dataScope", "enableState", "deptType", "authorities", "remark"})
@Entity
@Table(indexes = {@Index(columnList = "updateAt")})
public class Role extends BaseEntity {

    /**
     * 名称，系统内置角色的名称和类型一致
     */
    @Column(nullable = false, unique = true)
    public String name;

    /**
     * 角色类型，除自定义之外，都是系统内置角色
     */
    @Column(nullable = false)
    @Enumerated(EnumType.STRING)
    public Type type = Type.自定义;

    /**
     * 数据访问范围
     */
    @Column(nullable = false)
    @Enumerated(EnumType.STRING)
    public DataScope dataScope = DataScope.个人;

    /**
     * 启用状态
     */
    @Column(nullable = false)
    @Enumerated(EnumType.STRING)
    public EnableState enableState = EnableState.启用;

    /**
     * 所属部门类型
     */
    @Column(nullable = false)
    @Enumerated(EnumType.STRING)
    public Dept.Type deptType = Dept.Type.其它;

    /**
     * 权限集合
     */
    @ElementCollection
    @Enumerated(EnumType.STRING)
    public Set<Authority> authorities;

    /**
     * 备注说明
     */
    public String remark;

    public enum Type {
        自定义,
        系统管理员,
        部门经理,
        业务员
    }

    public enum DataScope {
        全局,
        部门,
        个人
    }

}

