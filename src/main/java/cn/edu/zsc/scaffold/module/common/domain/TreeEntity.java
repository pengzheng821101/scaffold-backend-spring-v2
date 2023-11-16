package cn.edu.zsc.scaffold.module.common.domain;

import com.fasterxml.jackson.annotation.JsonInclude;
import lombok.Getter;
import lombok.Setter;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;

import javax.persistence.Column;
import javax.persistence.Id;
import javax.persistence.MappedSuperclass;
import javax.persistence.Transient;
import java.io.Serializable;
import java.time.LocalDateTime;
import java.util.SortedSet;

/**
 * @author pengzheng
 */
@Setter
@Getter
@MappedSuperclass
public class TreeEntity implements Serializable, Comparable<TreeEntity> {

    /**
     * ID主键，根节点的编号为#
     * 遵循一定规律的编号，如parentId是#01，这id必须以#01为前缀
     */
    @Id
    public String id;

    /**
     * 父节点ID
     */
    public String parentId;

    /**
     * 名称
     */
    @Column(nullable = false)
    public String name;

    /**
     * ID路径，不存入数据库
     * 由根节点开始，一直到本节点，该路径所有节点ID组成的字符串，以"/"为分隔符
     * 例如：#/#01/#0101
     */
    @Transient
    @JsonInclude
    public String idPath;

    /**
     * Name路径，不存入数据库
     * 由根节点开始，一直到本节点，该路径所有节点Name组成的字符串，以"/"为分隔符
     * 例如：总公司/分公司1/部门1
     */
    @Transient
    @JsonInclude
    public String namePath;

    /**
     * 子节点ID集合，以ID排序，不存入数据库
     */
    @Transient
    @JsonInclude
    public SortedSet<String> childIds;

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
        TreeEntity that = (TreeEntity) o;
        return id.equals(that.id);
    }

    @Override
    public int hashCode() {
        return getClass().getName().hashCode() + id.hashCode();
    }

    @Override
    public int compareTo(TreeEntity o) {
        return this.id.compareTo(o.id);
    }

    public TreeEntity(String id, String parentId, String name) {
        this.id = id;
        this.parentId = parentId;
        this.name = name;
    }

    public TreeEntity() {
    }
}
