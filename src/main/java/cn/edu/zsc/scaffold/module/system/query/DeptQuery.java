package cn.edu.zsc.scaffold.module.system.query;

import cn.edu.zsc.scaffold.module.common.domain.EnableState;
import cn.edu.zsc.scaffold.module.system.domain.Dept;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * 部门Query
 *
 * @author pengzheng
 */
@Data
@AllArgsConstructor
@NoArgsConstructor
public class DeptQuery {

    /**
     * 父部门ID
     */
    public String parentId;

    /**
     * 部门类型
     */
    public Dept.Type type;

    /**
     * 名称，模糊查询
     */
    public String name;

    /**
     * 启用状态
     */
    public EnableState enableState;
}
