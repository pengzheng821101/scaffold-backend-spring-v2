package cn.edu.zsc.scaffold.module.system.vo;

import cn.edu.zsc.scaffold.module.common.domain.EnableState;
import cn.edu.zsc.scaffold.module.common.vo.TreeVo;
import cn.edu.zsc.scaffold.module.system.domain.Dept;
import lombok.Setter;
import org.springframework.beans.BeanUtils;

/**
 * 组织部门
 *
 * @author pengzheng
 */
@Setter
public class DeptVo extends TreeVo {

    /**
     * 类型
     */
    public Dept.Type type;

    /**
     * 启用状态
     */
    public EnableState enableState;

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

    public static DeptVo from(Dept domain) {
        //TODO: remark属性返回值为null?
        System.out.println(domain.remark);
        DeptVo vo = new DeptVo();
        BeanUtils.copyProperties(domain, vo);
        return vo;
    }
}
