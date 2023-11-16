package cn.edu.zsc.scaffold.framework.message.email;

import cn.edu.zsc.scaffold.module.notice.domain.Message;
import cn.edu.zsc.scaffold.module.notice.domain.MessageType;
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
class EmailSenderIntegrationTest {

    @Autowired
    private EmailSender sender;

    @Test
    void sendSingle() {
        String email = "pengzheng@zsc.edu.cn";
        Message message = new Message(MessageType.测试, true, true, false, true, "测试",
            "测试内容", null);
        sender.send(email, message);
    }

    @Test
    void sendBatch() {
        Set<String> emails = Sets.newLinkedHashSet("pengzheng@zsc.edu.cn", "17407633@qq.com");
        Message message = new Message(MessageType.测试, true, true, false, true, "测试",
            "测试内容", null);
        sender.send(emails, message);
    }
}
