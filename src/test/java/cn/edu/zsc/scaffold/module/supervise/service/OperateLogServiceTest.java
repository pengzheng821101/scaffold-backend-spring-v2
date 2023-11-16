package cn.edu.zsc.scaffold.module.supervise.service;


import cn.edu.zsc.scaffold.module.supervise.domain.OperateLog;
import cn.edu.zsc.scaffold.module.supervise.service.OperateLogService;
import cn.edu.zsc.scaffold.module.supervise.domain.OperateLogBuilder;
import cn.edu.zsc.scaffold.module.supervise.query.OperateLogQuery;
import cn.edu.zsc.scaffold.module.supervise.repo.OperateLogRepo;
import org.junit.jupiter.api.AfterEach;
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
public class OperateLogServiceTest {

    @Autowired
    private OperateLogService service;

    @Autowired
    private OperateLogRepo repo;

    private OperateLog operateLog;

    @BeforeEach
    public void setUp() throws Exception {
        operateLog = repo.save(OperateLogBuilder.anOperateLog().build());
    }

    @AfterEach
    public void tearDown() {
        repo.deleteAll();
    }

    @Test
    public void page() {
        OperateLogQuery query = new OperateLogQuery(operateLog.name, operateLog.deptName, operateLog.module,
            operateLog.action, operateLog.result, operateLog.operateTime.minusDays(1), operateLog.operateTime.plusDays(1));
        assertEquals(1, service.page(query, Pageable.unpaged()).getTotalElements());
    }

}
