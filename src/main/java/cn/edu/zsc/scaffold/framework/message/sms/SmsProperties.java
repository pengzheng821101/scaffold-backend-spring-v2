package cn.edu.zsc.scaffold.framework.message.sms;

import lombok.Data;
import org.springframework.boot.context.properties.ConfigurationProperties;

/**
 * @author pengzheng
 */
@Data
@ConfigurationProperties("sms")
public class SmsProperties {
    public String apiKey = "4d8de516324886549d0ba3ddc4bf6f47";
    public String singleSendUrl = "https://sms.yunpian.com/v2/sms/single_send.json";
    public String batchSendUrl = "https://sms.yunpian.com/v2/sms/batch_send.json";
}
