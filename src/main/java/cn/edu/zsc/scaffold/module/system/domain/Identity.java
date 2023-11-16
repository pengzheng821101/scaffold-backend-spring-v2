package cn.edu.zsc.scaffold.module.system.domain;

import cn.edu.zsc.scaffold.module.common.domain.EnableState;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import javax.persistence.Embeddable;
import javax.persistence.ManyToOne;
import java.util.Objects;

/**
 * 用户身份（部门+角色）
 *
 * @author pengzheng
 */
@Setter
@Getter
@AllArgsConstructor
@NoArgsConstructor
@Embeddable
public class Identity {

    /**
     * 所属部门
     */
    @ManyToOne
    public Dept dept;

    /**
     * 角色权限
     */
    @ManyToOne
    public Role role;

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Identity identity = (Identity) o;
        return dept.equals(identity.dept) &&
            role.equals(identity.role);
    }

    @Override
    public int hashCode() {
        return Objects.hash(dept, role);
    }

    public boolean enabled() {
        if (dept == null || role == null) {
            return false;
        }
        return dept.enableState == EnableState.启用 && role.enableState == EnableState.启用;
    }
}
