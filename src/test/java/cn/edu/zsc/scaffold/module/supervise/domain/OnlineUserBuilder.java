package cn.edu.zsc.scaffold.module.supervise.domain;

import org.apache.catalina.util.StandardSessionIdGenerator;

import java.time.LocalDateTime;

import static org.apache.commons.lang3.RandomStringUtils.randomAlphabetic;

/**
 * @author pengzheng
 */
public final class OnlineUserBuilder {
    public String sessionId;
    public String username;
    public String name;
    public String deptName;
    public String ip;
    public String browser;
    public String os;
    public LocalDateTime loginTime;

    private OnlineUserBuilder() {
        this.sessionId = new StandardSessionIdGenerator().generateSessionId();
        this.username = randomAlphabetic(5);
        this.name = randomAlphabetic(5);
        this.deptName = randomAlphabetic(5);
        this.ip = "192.168.1.1";
        this.browser = "chrome";
        this.os = "Windows";
        this.loginTime = LocalDateTime.now();
    }

    public static OnlineUserBuilder anOnlineUser() {
        return new OnlineUserBuilder();
    }

    public OnlineUserBuilder sessionId(String sessionId) {
        this.sessionId = sessionId;
        return this;
    }

    public OnlineUserBuilder username(String username) {
        this.username = username;
        return this;
    }

    public OnlineUserBuilder name(String name) {
        this.name = name;
        return this;
    }

    public OnlineUserBuilder deptName(String deptName) {
        this.deptName = deptName;
        return this;
    }

    public OnlineUserBuilder ip(String ip) {
        this.ip = ip;
        return this;
    }

    public OnlineUserBuilder browser(String browser) {
        this.browser = browser;
        return this;
    }

    public OnlineUserBuilder os(String os) {
        this.os = os;
        return this;
    }

    public OnlineUserBuilder loginTime(LocalDateTime loginTime) {
        this.loginTime = loginTime;
        return this;
    }

    public OnlineUser build() {
        OnlineUser onlineUser = new OnlineUser();
        onlineUser.setSessionId(sessionId);
        onlineUser.setUsername(username);
        onlineUser.setName(name);
        onlineUser.setDeptName(deptName);
        onlineUser.setIp(ip);
        onlineUser.setBrowser(browser);
        onlineUser.setOs(os);
        onlineUser.setLoginTime(loginTime);
        return onlineUser;
    }
}
