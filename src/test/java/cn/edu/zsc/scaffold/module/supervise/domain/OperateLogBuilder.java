package cn.edu.zsc.scaffold.module.supervise.domain;

import cn.edu.zsc.scaffold.framework.log.Log;
import org.apache.commons.lang3.RandomUtils;

import java.time.LocalDateTime;

import static org.apache.commons.lang3.RandomStringUtils.randomAlphabetic;

/**
 * @author pengzheng
 */
public final class OperateLogBuilder {
    public Long id;
    public String username;
    public String name;
    public String deptName;
    public String module;
    public Log.Action action = Log.Action.其他;
    public OperateLog.Result result = OperateLog.Result.成功;
    public String method;
    public String url;
    public LocalDateTime operateTime;
    public String params;
    public String message;

    private OperateLogBuilder() {
        this.id = RandomUtils.nextLong(1, 100);
        this.username = randomAlphabetic(5);
        this.name = randomAlphabetic(5);
        this.deptName = randomAlphabetic(5);
        this.module = randomAlphabetic(5);
        this.method = randomAlphabetic(8);
        this.url = randomAlphabetic(8);
        this.operateTime = LocalDateTime.now();
        this.params = randomAlphabetic(8);
        this.message = randomAlphabetic(8);
    }

    public static OperateLogBuilder anOperateLog() {
        return new OperateLogBuilder();
    }

    public OperateLogBuilder id(Long id) {
        this.id = id;
        return this;
    }

    public OperateLogBuilder username(String username) {
        this.username = username;
        return this;
    }

    public OperateLogBuilder name(String name) {
        this.name = name;
        return this;
    }

    public OperateLogBuilder deptName(String deptName) {
        this.deptName = deptName;
        return this;
    }

    public OperateLogBuilder module(String module) {
        this.module = module;
        return this;
    }

    public OperateLogBuilder action(Log.Action action) {
        this.action = action;
        return this;
    }

    public OperateLogBuilder result(OperateLog.Result result) {
        this.result = result;
        return this;
    }

    public OperateLogBuilder method(String method) {
        this.method = method;
        return this;
    }

    public OperateLogBuilder url(String url) {
        this.url = url;
        return this;
    }

    public OperateLogBuilder operateTime(LocalDateTime operateTime) {
        this.operateTime = operateTime;
        return this;
    }

    public OperateLogBuilder params(String params) {
        this.params = params;
        return this;
    }

    public OperateLogBuilder message(String message) {
        this.message = message;
        return this;
    }

    public OperateLog build() {
        OperateLog operateLog = new OperateLog();
        operateLog.setId(id);
        operateLog.setUsername(username);
        operateLog.setName(name);
        operateLog.setDeptName(deptName);
        operateLog.setModule(module);
        operateLog.setAction(action);
        operateLog.setResult(result);
        operateLog.setMethod(method);
        operateLog.setUrl(url);
        operateLog.setOperateTime(operateTime);
        operateLog.setParams(params);
        operateLog.setMessage(message);
        return operateLog;
    }
}
