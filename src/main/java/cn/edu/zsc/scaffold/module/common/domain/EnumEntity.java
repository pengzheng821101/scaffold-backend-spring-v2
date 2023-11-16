package cn.edu.zsc.scaffold.module.common.domain;

import lombok.Getter;
import lombok.Setter;
import org.hibernate.annotations.UpdateTimestamp;

import javax.persistence.EnumType;
import javax.persistence.Enumerated;
import javax.persistence.Id;
import javax.persistence.MappedSuperclass;
import java.io.Serializable;
import java.time.LocalDateTime;
import java.util.Objects;

/**
 * @author pengzheng
 */
@Setter
@Getter
@MappedSuperclass
public class EnumEntity<ID extends Enum<ID>> implements Serializable {

    /**
     * 主键
     */
    @Id
    @Enumerated(EnumType.STRING)
    public ID id;

    /**
     * 更新时间
     */
    @UpdateTimestamp
    public LocalDateTime updateAt;

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        EnumEntity<?> that = (EnumEntity<?>) o;
        return Objects.equals(getId(), that.getId());
    }

    @Override
    public int hashCode() {
        return Objects.hash(getId());
    }
}
