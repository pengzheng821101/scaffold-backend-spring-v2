package cn.edu.zsc.scaffold.module.supervise.domain;

import org.apache.commons.lang3.RandomUtils;

import java.time.LocalDateTime;

import static org.apache.commons.lang3.RandomStringUtils.randomAlphabetic;

/**
 * @author pengzheng
 */
public final class LoginLogBuilder {
    public Long id;
    public String username;
    public String name;
    public String deptName;
    public String ip;
    public String browser;
    public String os;
    public LocalDateTime loginTime;
    public LoginLog.Result result = LoginLog.Result.登陆成功;

    private LoginLogBuilder() {
        this.id = RandomUtils.nextLong(1, 100);
        this.username = randomAlphabetic(5);
        this.name = randomAlphabetic(5);
        this.deptName = randomAlphabetic(5);
        this.ip = "192.168.1.1";
        this.browser = "chrome";
        this.os = "Windows";
        this.loginTime = LocalDateTime.now();
    }

    public static LoginLogBuilder aLoginLog() {
        return new LoginLogBuilder();
    }

    public LoginLogBuilder username(String username) {
        this.username = username;
        return this;
    }

    public LoginLogBuilder name(String name) {
        this.name = name;
        return this;
    }

    public LoginLogBuilder deptName(String deptName) {
        this.deptName = deptName;
        return this;
    }

    public LoginLogBuilder ip(String ip) {
        this.ip = ip;
        return this;
    }

    public LoginLogBuilder browser(String browser) {
        this.browser = browser;
        return this;
    }

    public LoginLogBuilder os(String os) {
        this.os = os;
        return this;
    }

    public LoginLogBuilder loginTime(LocalDateTime loginTime) {
        this.loginTime = loginTime;
        return this;
    }

    public LoginLogBuilder result(LoginLog.Result result) {
        this.result = result;
        return this;
    }

    public LoginLog build() {
        LoginLog loginLog = new LoginLog();
        loginLog.setId(id);
        loginLog.setUsername(username);
        loginLog.setName(name);
        loginLog.setDeptName(deptName);
        loginLog.setIp(ip);
        loginLog.setBrowser(browser);
        loginLog.setOs(os);
        loginLog.setLoginTime(loginTime);
        loginLog.setResult(result);
        return loginLog;
    }
}
