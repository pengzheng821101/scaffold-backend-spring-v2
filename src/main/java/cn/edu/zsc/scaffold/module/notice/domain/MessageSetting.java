package cn.edu.zsc.scaffold.module.notice.domain;

import cn.edu.zsc.scaffold.module.common.domain.EnumEntity;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import javax.persistence.Entity;

/**
 * 系统默认消息设置
 *
 * @author pengzheng
 */
@Setter
@Getter
@NoArgsConstructor
@AllArgsConstructor
@Entity
public class MessageSetting extends EnumEntity<MessageType> {

    /**
     * 是否发送邮件
     */
    public boolean email;

    /**
     * 是否发送短信
     */
    public boolean sms;

    /**
     * 消息内容是否富文本，True则以富文本形式发送
     */
    public boolean html;

    /**
     * 模板内容
     */
    public String template;

    /**
     * 是否停用
     */
    public boolean disabled;

    /**
     * 备注说明
     */
    public String remark;
}
