package cn.edu.zsc.scaffold.module.supervise.repo;

import cn.edu.zsc.scaffold.module.common.repo.BaseRepo;
import cn.edu.zsc.scaffold.module.supervise.domain.OperateLog;
import cn.edu.zsc.scaffold.module.supervise.domain.QOperateLog;
import cn.edu.zsc.scaffold.module.supervise.query.OperateLogQuery;
import cn.hutool.core.util.ObjectUtil;
import com.querydsl.core.BooleanBuilder;
import com.querydsl.core.types.Predicate;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;


/**
 * 操作日志Repo
 *
 * @author pengzheng
 */
public interface OperateLogRepo extends BaseRepo<OperateLog, Long> {

    default Predicate predicate(OperateLogQuery query) {
        BooleanBuilder predicate = new BooleanBuilder();
        if (ObjectUtil.isNotEmpty(query.result)) {
            predicate.and(QOperateLog.operateLog.result.eq(query.result));
        }
        if (query.operateTimeBegin != null || query.operateTimeEnd != null) {
            predicate.and(QOperateLog.operateLog.operateTime.between(query.operateTimeBegin, query.operateTimeEnd));
        }
        if (ObjectUtil.isNotEmpty(query.name)) {
            predicate.and(QOperateLog.operateLog.username.eq(query.name)
                .or(QOperateLog.operateLog.name.contains(query.name)));
        }
        if (ObjectUtil.isNotEmpty(query.deptName)) {
            predicate.and(QOperateLog.operateLog.deptName.eq(query.deptName));
        }
        if (ObjectUtil.isNotEmpty(query.module)) {
            predicate.and(QOperateLog.operateLog.module.eq(query.module));
        }
        if (ObjectUtil.isNotEmpty(query.action)) {
            predicate.and(QOperateLog.operateLog.action.eq(query.action));
        }
        return predicate;
    }

    default Page<OperateLog> page(OperateLogQuery query, Pageable pageable) {
        Predicate predicate = predicate(query);
        if (pageable == null) {
            return page(predicate, Sort.by(Sort.Direction.DESC, "operateTime"));
        }
        return page(predicate, pageable);
    }

}
