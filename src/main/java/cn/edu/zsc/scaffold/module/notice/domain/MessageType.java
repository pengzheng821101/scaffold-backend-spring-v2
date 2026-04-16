package cn.edu.zsc.scaffold.module.notice.domain;

import com.google.common.collect.ImmutableMap;

import java.util.Map;

/**
 * 消息类型 TODO: 通过配置文件设置payload
 *
 * @author pengzheng
 */
public enum MessageType {
    测试(ImmutableMap.of("testContent", "测试内容")),
    重置密码(ImmutableMap.of("name", "用户姓名", "time", "重置时间")),
    短信验证码(ImmutableMap.of("code", "验证码"));

    public final Map<String, String> keys;

    MessageType(Map<String, String> keys) {
        this.keys = keys;
    }
}
