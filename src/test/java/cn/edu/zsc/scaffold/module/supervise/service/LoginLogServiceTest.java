package cn.edu.zsc.scaffold.module.supervise.service;

import cn.edu.zsc.scaffold.module.supervise.domain.LoginLog;
import cn.edu.zsc.scaffold.module.supervise.service.LoginLogService;
import cn.edu.zsc.scaffold.module.supervise.domain.LoginLogBuilder;
import cn.edu.zsc.scaffold.module.supervise.query.LoginLogQuery;
import cn.edu.zsc.scaffold.module.supervise.repo.LoginLogRepo;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.data.domain.Pageable;
import org.springframework.test.context.ActiveProfiles;

import static org.junit.jupiter.api.Assertions.assertEquals;

/**
 * @author pengzheng
 */
@ActiveProfiles("test")
@SpringBootTest
public class LoginLogServiceTest {

    @Autowired
    private LoginLogService service;

    @Autowired
    private LoginLogRepo repo;

    private LoginLog loginLog;

    @BeforeEach
    public void setUp() {
        loginLog = LoginLogBuilder.aLoginLog().build();
        repo.save(loginLog);
    }

    @AfterEach
    public void tearDown() {
        repo.deleteAll();
    }

    @Test
    public void query() {
        LoginLogQuery query = new LoginLogQuery(loginLog.username, null, null, null, null, null);
        assertEquals(1, service.page(query, Pageable.unpaged()).getContent().size());
    }

    @Test
    public void create() {
        LoginLog result = service.create(loginLog.username, loginLog.name, loginLog.deptName,
            loginLog.ip, loginLog.browser, loginLog.os,
            loginLog.loginTime, loginLog.result);
        Assertions.assertTrue(repo.existsById(result.id));
    }

}
