package cn.edu.zsc.scaffold.module.notice.domain;

import cn.edu.zsc.scaffold.module.common.domain.BaseEntityBuilder;
import cn.edu.zsc.scaffold.module.system.domain.Attachment;

import java.util.ArrayList;
import java.util.List;

import static org.apache.commons.lang3.RandomStringUtils.randomAlphabetic;

/**
 * @author pengzheng
 */
public final class MessageBuilder extends BaseEntityBuilder {
    public MessageType type = MessageType.测试;
    public boolean system;
    public boolean email;
    public boolean sms;
    public boolean html;
    public String title;
    public String content;
    public List<Attachment> attachments;

    private MessageBuilder() {
        this.title = randomAlphabetic(5);
        this.content = randomAlphabetic(20);
        this.attachments = new ArrayList<>();
    }

    public static MessageBuilder aMessage() {
        return new MessageBuilder();
    }

    public MessageBuilder type(MessageType type) {
        this.type = type;
        return this;
    }

    public MessageBuilder system(boolean system) {
        this.system = system;
        return this;
    }

    public MessageBuilder email(boolean email) {
        this.email = email;
        return this;
    }

    public MessageBuilder sms(boolean sms) {
        this.sms = sms;
        return this;
    }

    public MessageBuilder html(boolean html) {
        this.html = html;
        return this;
    }

    public MessageBuilder title(String title) {
        this.title = title;
        return this;
    }

    public MessageBuilder content(String content) {
        this.content = content;
        return this;
    }

    public MessageBuilder attachments(List<Attachment> attachments) {
        this.attachments = attachments;
        return this;
    }

    public Message build() {
        Message message = new Message();
        message.setCreateAt(createAt);
        message.setUpdateAt(updateAt);
        message.setType(type);
        message.setSystem(system);
        message.setEmail(email);
        message.setSms(sms);
        message.setHtml(html);
        message.setTitle(title);
        message.setContent(content);
        message.setAttachments(attachments);
        return message;
    }
}
