package cn.edu.zsc.scaffold.module.notice.domain;

import capital.scalable.restdocs.jackson.RestdocsNotExpanded;
import cn.edu.zsc.scaffold.module.common.domain.BaseEntity;
import cn.edu.zsc.scaffold.module.system.domain.Attachment;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.hibernate.annotations.Fetch;
import org.hibernate.annotations.FetchMode;

import javax.persistence.*;
import java.util.List;

/**
 * 消息
 *
 * @author pengzheng
 */
@Setter
@Getter
@NoArgsConstructor
@AllArgsConstructor
@Entity
public class Message extends BaseEntity {

    /**
     * 消息类型
     */
    @Enumerated(EnumType.STRING)
    public MessageType type = MessageType.测试;

    /**
     * 是否系统生成
     */
    public boolean system;

    /**
     * 是否需要发送邮件
     */
    public boolean email;

    /**
     * 是否需要发送短信
     */
    public boolean sms;

    /**
     * 消息内容是否富文本，True则以富文本形式发送
     */
    public boolean html;

    /**
     * 主题，对于系统内置消息类型，主题和类型名称一致
     */
    @Column(nullable = false)
    public String title;

    /**
     * 消息内容
     */
    @Lob
    @Basic(fetch = FetchType.LAZY)
    public String content;

    @RestdocsNotExpanded
    @ManyToMany
    @Fetch(FetchMode.SUBSELECT)
    @OrderBy("uploadAt ASC")
    public List<Attachment> attachments;

}
