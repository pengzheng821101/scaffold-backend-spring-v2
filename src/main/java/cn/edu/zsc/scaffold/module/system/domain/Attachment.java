package cn.edu.zsc.scaffold.module.system.domain;

import com.fasterxml.jackson.databind.annotation.JsonSerialize;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.springframework.core.io.FileSystemResource;

import javax.persistence.*;
import java.io.Serializable;
import java.time.LocalDateTime;

/**
 * 附件
 *
 * @author pengzheng
 */
@NoArgsConstructor
@Getter
@Setter
@Entity
public class Attachment implements Serializable {

    private static final String PREFIX = "/api/rest/attachment/";

    /**
     * ID，用文件和文件名的SHA-1值生成
     */
    @Id
    public String id;

    /**
     * 文件名
     */
    @Column(nullable = false)
    public String filename;

    /**
     * 附件文件类型
     */
    public String mimeType;

    /**
     * 附件功能类型
     */
    @Column(nullable = false)
    @Enumerated(EnumType.STRING)
    public Type type = Type.其他;

    /**
     * 文件上传时间
     */
    public LocalDateTime uploadAt;

    /**
     * 文件下载链接
     */
    @JsonSerialize
    @Transient
    public String url;

    public Attachment(String id, String filename, String mimeType, Type type, LocalDateTime uploadAt) {
        this.id = id;
        this.filename = filename;
        this.mimeType = mimeType;
        this.type = type;
        this.uploadAt = uploadAt;
        this.url = PREFIX + id;
    }

    public void setId(String id) {
        this.id = id;
        this.url = PREFIX + id;
    }

    public String getUrl() {
        return PREFIX + id;
    }

    /**
     * 枚举类：附件功能类型
     */
    public enum Type {
        其他,
        头像
    }

    @AllArgsConstructor
    public static final class Wrapper {

        public Attachment attachment;

        public FileSystemResource resource;

    }

}
