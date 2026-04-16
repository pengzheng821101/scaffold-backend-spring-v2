package cn.edu.zsc.scaffold.framework.log;

import java.lang.annotation.*;

/**
 * @author pengzheng
 */
@Target({ElementType.METHOD})
@Retention(RetentionPolicy.RUNTIME)
@Documented
public @interface Log {

    String module() default "";

    Action action();

    /**
     * 枚举：操作类型
     */
    enum Action {
        查询,
        新增,
        更新,
        启用停用,
        删除,
        触发,
        其他
    }
}
