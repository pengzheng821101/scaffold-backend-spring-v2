package cn.edu.zsc.scaffold.module.common.vo;

import lombok.Data;

import javax.persistence.Column;
import javax.persistence.Id;
import java.io.Serializable;
import java.time.LocalDateTime;

/**
 * Vo基类
 *
 * @author pengzheng
 */
@Data
public class TreeVo implements Serializable {

    /**
     * ID主键，根节点的编号为#
     */
    public String id;

    /**
     * 父节点ID
     */
    public String parentId;

    /**
     * 名称
     */
    public String name;

    /**
     * 备注说明
     */
    public String remark;

    /**
     * 创建时间
     */
    public LocalDateTime createAt;

    /**
     * 更新时间
     */
    public LocalDateTime updateAt;

}
