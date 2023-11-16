package cn.edu.zsc.scaffold.module.common.domain;

import java.time.LocalDateTime;

/**
 * @author pengzheng
 */
public class BaseEntityBuilder {
    public Long id = -1L;
    public LocalDateTime createAt;
    public LocalDateTime updateAt;

    public BaseEntityBuilder() {
        createAt = LocalDateTime.now();
        updateAt = LocalDateTime.now();
    }

}
