package cn.edu.zsc.scaffold.module.system.repo;


import cn.edu.zsc.scaffold.module.common.repo.BaseRepo;
import cn.edu.zsc.scaffold.module.system.domain.Job;
import cn.edu.zsc.scaffold.module.system.domain.QJob;
import cn.edu.zsc.scaffold.module.system.query.JobQuery;
import cn.hutool.core.util.ObjectUtil;
import com.querydsl.core.BooleanBuilder;
import com.querydsl.core.types.Predicate;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;

/**
 * 任务Repo
 *
 * @author pengzheng
 */
public interface JobRepo extends BaseRepo<Job, Long> {

    default Predicate predicate(JobQuery query) {
        BooleanBuilder predicate = new BooleanBuilder();
        if (ObjectUtil.isNotEmpty(query.name)) {
            predicate.and(QJob.job.name.contains(query.name));
        }
        if (ObjectUtil.isNotEmpty(query.type)) {
            predicate.and(QJob.job.type.contains(query.type));
        }
        if (ObjectUtil.isNotEmpty(query.enableState)) {
            predicate.and(QJob.job.enableState.eq(query.enableState));
        }
        return predicate;
    }

    default Page<Job> page(JobQuery query, Pageable pageable) {
        Predicate predicate = predicate(query);
        if (pageable == null) {
            return page(predicate, Sort.by(Sort.Direction.DESC, "updateAt"));
        }
        return page(predicate, pageable);
    }

}
