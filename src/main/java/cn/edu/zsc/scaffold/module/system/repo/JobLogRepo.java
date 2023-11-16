package cn.edu.zsc.scaffold.module.system.repo;


import cn.edu.zsc.scaffold.module.common.repo.BaseRepo;
import cn.edu.zsc.scaffold.module.system.domain.JobLog;
import cn.edu.zsc.scaffold.module.system.domain.QJobLog;
import cn.edu.zsc.scaffold.module.system.query.JobLogQuery;
import cn.hutool.core.util.ObjectUtil;
import com.querydsl.core.BooleanBuilder;
import com.querydsl.core.types.Predicate;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;

/**
 * 任务记录Repo
 *
 * @author pengzheng
 */
public interface JobLogRepo extends BaseRepo<JobLog, Long> {

    default Predicate predicate(JobLogQuery query) {
        BooleanBuilder predicate = new BooleanBuilder();
        if (ObjectUtil.isNotEmpty(query.jobId)) {
            predicate.and(QJobLog.jobLog.jobId.eq(query.jobId));
        }
        if (ObjectUtil.isNotEmpty(query.jobName)) {
            predicate.and(QJobLog.jobLog.jobName.contains(query.jobName));
        }
        if (ObjectUtil.isNotEmpty(query.jobType)) {
            predicate.and(QJobLog.jobLog.jobType.contains(query.jobType));
        }
        if (ObjectUtil.isNotEmpty(query.result)) {
            predicate.and(QJobLog.jobLog.result.eq(query.result));
        }
        if (query.startTimeBegin != null || query.startTimeEnd != null) {
            predicate.and(QJobLog.jobLog.startTime.between(query.startTimeBegin, query.startTimeEnd));
        }
        return predicate;
    }

    default Page<JobLog> page(JobLogQuery query, Pageable pageable) {
        Predicate predicate = predicate(query);
        if (pageable == null) {
            return page(predicate, Sort.by(Sort.Direction.DESC, "startTime"));
        }
        return page(predicate, pageable);
    }

}
