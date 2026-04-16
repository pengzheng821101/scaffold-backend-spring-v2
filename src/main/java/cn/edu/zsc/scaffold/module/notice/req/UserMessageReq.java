package cn.edu.zsc.scaffold.module.notice.req;

import cn.edu.zsc.scaffold.module.notice.domain.MessageType;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import javax.validation.constraints.NotBlank;
import javax.validation.constraints.NotEmpty;
import javax.validation.constraints.NotNull;
import java.util.Set;

/**
 * @author pengzheng
 */
@Data
@AllArgsConstructor
@NoArgsConstructor
public class UserMessageReq {

    /**
     * 用户ID集合
     */
    @NotEmpty(message = "接收用户不能为空")
    public Set<Long> userIds;

    /**
     * 消息类型
     */
    @NotNull(message = "消息类型不能为空")
    public MessageType type;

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
     * 消息标题
     */
    @NotBlank(message = "消息标题不能为空")
    public String title;

    /**
     * 消息内容
     */
    @NotBlank(message = "消息内容不能为空")
    public String content;

    /**
     * 附件ID集合
     */
    public Set<String> attachmentIds;

}
