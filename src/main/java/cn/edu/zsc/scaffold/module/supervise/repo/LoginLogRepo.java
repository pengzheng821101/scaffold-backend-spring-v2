package cn.edu.zsc.scaffold.module.supervise.repo;

import cn.edu.zsc.scaffold.module.common.repo.BaseRepo;
import cn.edu.zsc.scaffold.module.supervise.domain.LoginLog;
import cn.edu.zsc.scaffold.module.supervise.domain.QLoginLog;
import cn.edu.zsc.scaffold.module.supervise.query.LoginLogQuery;
import cn.hutool.core.util.ObjectUtil;
import com.querydsl.core.BooleanBuilder;
import com.querydsl.core.types.Predicate;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;

/**
 * 登录日志Repo
 *
 * @author pengzheng
 */
public interface LoginLogRepo extends BaseRepo<LoginLog, Long> {

    default Predicate predicate(LoginLogQuery query) {
        BooleanBuilder predicate = new BooleanBuilder();
        if (ObjectUtil.isNotEmpty(query.name)) {
            predicate.and(QLoginLog.loginLog.username.eq(query.name)
                .or(QLoginLog.loginLog.name.contains(query.name)));
        }
        if (ObjectUtil.isNotEmpty(query.deptName)) {
            predicate.and(QLoginLog.loginLog.deptName.eq(query.deptName));
        }
        if (ObjectUtil.isNotEmpty(query.ip)) {
            predicate.and(QLoginLog.loginLog.ip.eq(query.ip));
        }
        if (query.loginTimeBegin != null || query.loginTimeEnd != null) {
            predicate.and(QLoginLog.loginLog.loginTime.between(query.loginTimeBegin, query.loginTimeEnd));
        }
        if (ObjectUtil.isNotEmpty(query.result)) {
            predicate.and(QLoginLog.loginLog.result.eq(query.result));
        }
        return predicate;
    }

    default Page<LoginLog> page(LoginLogQuery query, Pageable pageable) {
        Predicate predicate = predicate(query);
        if (pageable == null) {
            return page(predicate, Sort.by(Sort.Direction.DESC, "loginTime"));
        }
        return page(predicate, pageable);
    }

}
