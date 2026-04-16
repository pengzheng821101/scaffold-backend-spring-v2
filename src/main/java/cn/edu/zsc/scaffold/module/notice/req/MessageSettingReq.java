package cn.edu.zsc.scaffold.module.notice.req;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * @author pengzheng
 */
@Data
@AllArgsConstructor
@NoArgsConstructor
public class MessageSettingReq {

    /**
     * 是否发送邮件
     */
    public boolean email;

    /**
     * 是否发送短信
     */
    public boolean sms;

    /**
     * 模板内容
     */
    public String template;

    /**
     * 备注说明
     */
    public String remark;

}
