package cn.edu.zsc.scaffold.module.notice.domain;

import cn.edu.zsc.scaffold.module.common.domain.BaseEntity;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import javax.persistence.Entity;
import javax.persistence.EnumType;
import javax.persistence.Enumerated;
import java.io.Serializable;
import java.time.LocalDateTime;

/**
 * 短信记录
 *
 * @author pengzheng
 */
@Setter
@Getter
@NoArgsConstructor
@AllArgsConstructor
@Entity
public class SmsLog extends BaseEntity implements Serializable {

    /**
     * 接收号码
     */
    public String phone;

    /**
     * 接收用户ID
     */
    public String userId;

    /**
     * 接收用户姓名
     */
    public String userName;

    /**
     * 消息类型
     */
    @Enumerated(EnumType.STRING)
    public MessageType type;

    /**
     * 短信内容
     */
    public String content;

    /**
     * 短信发送时间
     */
    public LocalDateTime sendTime;

    /**
     * 短信发送是否成功
     */
    public boolean result;

    /**
     * 服务器短信日志ID
     */
    public String serverLogId;

}
