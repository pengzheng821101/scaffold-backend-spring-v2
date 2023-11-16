package cn.edu.zsc.scaffold.module.common.vo;

import lombok.Data;

import java.io.Serializable;
import java.time.LocalDateTime;

/**
 * Vo基类
 *
 * @author pengzheng
 */
@Data
public class BaseVo implements Serializable {

    /**
     * 主键
     */
    public Long id;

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
