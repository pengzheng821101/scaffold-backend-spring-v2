package cn.edu.zsc.scaffold.module.common.domain;

import java.time.LocalDateTime;

import static org.apache.commons.lang3.RandomStringUtils.randomAlphabetic;

/**
 * @author pengzheng
 */
public class TreeEntityBuilder {
    public String id;
    public String parentId;
    public String name;
    public LocalDateTime createAt;
    public LocalDateTime updateAt;

    public TreeEntityBuilder(String id, String parentId) {
        this.id = id;
        this.parentId = parentId;
        this.name = randomAlphabetic(5);
        createAt = LocalDateTime.now();
        updateAt = LocalDateTime.now();
    }



}
