package cn.edu.zsc.scaffold.module.system.domain;

import cn.edu.zsc.scaffold.module.common.domain.BaseEntity;
import cn.edu.zsc.scaffold.module.common.domain.EnableState;
import lombok.Getter;
import lombok.Setter;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.EnumType;
import javax.persistence.Enumerated;

/**
 * 调度任务
 *
 * @author pengzheng
 */
@Setter
@Getter
@Entity
public class Job extends BaseEntity {

    /**
     * 任务名称
     */
    @Column(unique = true)
    public String name;

    /**
     * 任务类型
     */
    @Column(nullable = false)
    public String type;

    /**
     * 调用对象名称
     */
    @Column(nullable = false)
    public String beanName;

    /**
     * 调用对象方法名称
     */
    @Column(nullable = false)
    public String methodName;

    /**
     * 调用对象方法参数
     */
    public String methodParams;

    /**
     * cron表达式
     */
    @Column(nullable = false)
    public String cron;

    /**
     * 备注说明
     */
    public String remark;

    /**
     * 启用状态
     */
    @Column(nullable = false)
    @Enumerated(EnumType.STRING)
    public EnableState enableState = EnableState.启用;

    public String progressKey() {
        return this.beanName + "-" + this.methodName;
    }
}
