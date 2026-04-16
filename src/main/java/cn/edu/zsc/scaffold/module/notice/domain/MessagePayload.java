package cn.edu.zsc.scaffold.module.notice.domain;

/**
 * 消息内容
 *
 * @author pengzheng
 */
public abstract class MessagePayload {

    public MessageType type;

    public static class Test extends MessagePayload {
        public String testContent;

        public Test(String testContent) {
            this.type = MessageType.测试;
            this.testContent = testContent;
        }
    }

    public static class ResetPassword extends MessagePayload {
        public String name;
        public String time;

        public ResetPassword(String name, String time) {
            this.type = MessageType.重置密码;
            this.name = name;
            this.time = time;
        }
    }

    public static class ValildteCode extends MessagePayload {
        public String code;

        public ValildteCode(String code) {
            this.type = MessageType.短信验证码;
            this.code = code;
        }
    }

}
