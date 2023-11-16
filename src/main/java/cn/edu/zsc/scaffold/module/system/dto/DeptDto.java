package cn.edu.zsc.scaffold.module.system.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import javax.validation.constraints.NotBlank;

/**
 * 部门Dto
 *
 * @author pengzheng
 */
@Data
@AllArgsConstructor
@NoArgsConstructor
public class DeptDto {

    /**
     * 编码
     */
    @NotBlank(message = "编码不能为空")
    public String code;

    /**
     * 名称
     */
    @NotBlank(message = "名字不能为空")
    public String name;

    /**
     * 备注
     */
    public String remark;

}
