package cn.edu.zsc.scaffold.framework.message.sms;

import org.assertj.core.util.Sets;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.ActiveProfiles;

import java.util.Set;

/**
 * @author pengzheng
 */
@ActiveProfiles("test")
@SpringBootTest
class SmsSenderIntegrationTest {

    @Autowired
    private SmsSender sender;

    @Test
    void sendSingle() {
        String mobile = "13415366921";
        String text = "【彭政】各位尊敬的客户朋友们，新年好！";
        sender.send(mobile, text);
    }

    @Test
    void sendBatch() {
        Set<String> mobiles = Sets.newLinkedHashSet("13415366921", "13415302754");
        String text = "【彭政】各位尊敬的客户朋友们，新年好！";
        sender.send(mobiles, text);
    }
}
