package cn.edu.zsc.scaffold.module.supervise.service;

import cn.edu.zsc.scaffold.module.common.service.BaseService;
import cn.edu.zsc.scaffold.module.supervise.domain.OperateLog;
import cn.edu.zsc.scaffold.module.supervise.query.OperateLogQuery;
import cn.edu.zsc.scaffold.module.supervise.repo.OperateLogRepo;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

/**
 * 操作日志Service
 *
 * @author pengzheng
 */
@Service
public class OperateLogService extends BaseService<OperateLog, Long, OperateLogRepo> {

    public OperateLogService(OperateLogRepo repo) {
        this.repo = repo;
    }

    public Page<OperateLog> page(OperateLogQuery query, Pageable pageable) {
        return repo.page(query, pageable);
    }

}
