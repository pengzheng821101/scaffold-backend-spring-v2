package cn.edu.zsc.scaffold.module.system.query;

import cn.edu.zsc.scaffold.module.common.domain.EnableState;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * 调度任务Query
 *
 * @author pengzheng
 */
@Data
@AllArgsConstructor
@NoArgsConstructor
public class JobQuery {

    /**
     * 名称，模糊查询
     */
    public String name;

    /**
     * 类型，模糊查询
     */
    public String type;

    /**
     * 启用状态
     */
    public EnableState enableState;

}
