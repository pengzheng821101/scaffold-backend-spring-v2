package cn.edu.zsc.scaffold.module.notice.domain;

import java.time.LocalDateTime;

import static org.apache.commons.lang3.RandomStringUtils.randomAlphabetic;

/**
 * @author pengzheng
 */
public final class MessageSettingBuilder {
    public MessageType id;
    public LocalDateTime updateAt;
    public boolean email;
    public boolean sms;
    public boolean html;
    public String template;
    public boolean disabled;
    public String remark;

    private MessageSettingBuilder() {
        this.updateAt = LocalDateTime.now();
        this.template = "{{ keyName }}";
        this.remark = randomAlphabetic(10);
    }

    public static MessageSettingBuilder aMessageSetting() {
        return new MessageSettingBuilder();
    }

    public MessageSettingBuilder id(MessageType id) {
        this.id = id;
        return this;
    }

    public MessageSettingBuilder updateAt(LocalDateTime updateAt) {
        this.updateAt = updateAt;
        return this;
    }

    public MessageSettingBuilder email(boolean email) {
        this.email = email;
        return this;
    }

    public MessageSettingBuilder sms(boolean sms) {
        this.sms = sms;
        return this;
    }

    public MessageSettingBuilder html(boolean html) {
        this.html = html;
        return this;
    }

    public MessageSettingBuilder template(String template) {
        this.template = template;
        return this;
    }

    public MessageSettingBuilder disabled(boolean disabled) {
        this.disabled = disabled;
        return this;
    }

    public MessageSettingBuilder remark(String remark) {
        this.remark = remark;
        return this;
    }

    public MessageSetting build() {
        MessageSetting messageSetting = new MessageSetting();
        messageSetting.setId(id);
        messageSetting.setUpdateAt(updateAt);
        messageSetting.setEmail(email);
        messageSetting.setSms(sms);
        messageSetting.setHtml(html);
        messageSetting.setTemplate(template);
        messageSetting.setDisabled(disabled);
        messageSetting.setRemark(remark);
        return messageSetting;
    }
}
