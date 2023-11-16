package cn.edu.zsc.scaffold.module.common.domain;

import lombok.Getter;
import lombok.Setter;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;

import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.MappedSuperclass;
import java.io.Serializable;
import java.time.LocalDateTime;

/**
 * @author pengzheng
 */
@Setter
@Getter
@MappedSuperclass
public class BaseEntity implements Serializable {

    /**
     * 自增主键
     */
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    public Long id = -1L;

    /**
     * 创建时间
     */
    @CreationTimestamp
    public LocalDateTime createAt;

    /**
     * 更新时间
     */
    @UpdateTimestamp
    public LocalDateTime updateAt;

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || getClass() != o.getClass()) {
            return false;
        }
        BaseEntity that = (BaseEntity) o;
        return id.equals(that.id);
    }

    @Override
    public int hashCode() {
        return getClass().getName().hashCode() + id.hashCode();
    }
}
