package cn.edu.zsc.scaffold.module.notice.query;

import cn.edu.zsc.scaffold.module.notice.domain.MessageType;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.format.annotation.DateTimeFormat;

import java.time.LocalDateTime;
import java.util.Set;

/**
 * 用户消息Query
 *
 * @author pengzheng
 */
@Data
@AllArgsConstructor
@NoArgsConstructor
public class UserMessageQuery {

    /**
     * 用户ID
     */
    public Long userId;

    /**
     * 标题，模糊查询
     */
    public String title;

    /**
     * 消息类型
     */
    public Set<MessageType> types;

    /**
     * 用户名或真实姓名，用户名准确查询，姓名模糊查询
     */
    public String name;

    /**
     * 是否系统自动生成
     */
    public Boolean system;

    /**
     * 是否已读
     */
    public Boolean read;

    /**
     * 消息创建时间区间起始
     */
    @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME)
    public LocalDateTime createAtBegin;

    /**
     * 消息创建时间区间终止
     */
    @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME)
    public LocalDateTime createAtEnd;
}
