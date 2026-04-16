package cn.edu.zsc.scaffold.module.system.req;

import cn.edu.zsc.scaffold.module.system.domain.Dept;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import javax.validation.constraints.NotBlank;
import javax.validation.constraints.NotNull;

/**
 * 部门新增Req
 *
 * @author pengzheng
 */
@Data
@AllArgsConstructor
@NoArgsConstructor
public class DeptCreateReq {

    /**
     * ID
     */
    @NotBlank(message = "编号不能为空")
    public String id;

    /**
     * 父部门ID
     */
    @NotBlank(message = "父部门不能为空")
    public String parentId;

    /**
     * 名称
     */
    @NotBlank(message = "名字不能为空")
    public String name;

    /**
     * 类型
     */
    @NotNull(message = "类型不能为空")
    public Dept.Type type;

    /**
     * 负责人
     */
    public String principal;

    /**
     * 电话
     */
    public String phone;

    /**
     * 备注
     */
    public String remark;

}
