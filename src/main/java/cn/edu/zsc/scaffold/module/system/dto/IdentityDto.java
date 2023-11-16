package cn.edu.zsc.scaffold.module.system.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import javax.validation.constraints.NotBlank;
import javax.validation.constraints.NotNull;

/**
 * 用户身份Dto
 *
 * @author pengzheng
 */
@Data
@AllArgsConstructor
@NoArgsConstructor
public class IdentityDto {

    /**
     * 部门id
     */
    @NotBlank(message = "部门id不能为空")
    public String deptId;

    /**
     * 角色id
     */
    @NotNull(message = "角色id不能为空")
    public Long roleId;
}
