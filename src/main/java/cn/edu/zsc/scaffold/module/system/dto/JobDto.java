package cn.edu.zsc.scaffold.module.system.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import javax.validation.constraints.NotBlank;

/**
 * 调度任务Dto
 *
 * @author pengzheng
 */
@Data
@AllArgsConstructor
@NoArgsConstructor
public class JobDto {

    /**
     * 任务名称
     */
    @NotBlank(message = "任务名称不能为空")
    public String name;

    /**
     * 任务类型
     */
    @NotBlank(message = "任务类型不能为空")
    public String type;

    /**
     * 调用对象名称
     */
    @NotBlank(message = "调用对象名称不能为空")
    public String beanName;

    /**
     * 调用对象方法名称
     */
    @NotBlank(message = "调用对象方法名称不能为空")
    public String methodName;

    /**
     * 调用对象方法参数
     */
    public String methodParams;

    /**
     * cron表达式
     */
    @NotBlank(message = "cron表达式不能为空")
    public String cron;

    /**
     * 备注
     */
    public String remark;
}
