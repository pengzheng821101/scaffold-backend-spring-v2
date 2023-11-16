package cn.edu.zsc.scaffold.module.notice.repo;


import cn.edu.zsc.scaffold.module.common.repo.BaseRepo;
import cn.edu.zsc.scaffold.module.notice.domain.Bulletin;
import cn.edu.zsc.scaffold.module.notice.domain.QBulletin;
import cn.edu.zsc.scaffold.module.notice.query.BulletinQuery;
import cn.hutool.core.util.ObjectUtil;
import com.querydsl.core.BooleanBuilder;
import com.querydsl.core.types.Predicate;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;

/**
 * 公告Repo
 *
 * @author pengzheng
 */
public interface BulletinRepo extends BaseRepo<Bulletin, Long> {

    default Predicate predicate(BulletinQuery query) {
        BooleanBuilder predicate = new BooleanBuilder();
        if (ObjectUtil.isNotEmpty(query.title)) {
            predicate.and(QBulletin.bulletin.title.contains(query.title));
        }
        if (ObjectUtil.isNotEmpty(query.states)) {
            predicate.and(QBulletin.bulletin.state.in(query.states));
        }
        if (ObjectUtil.isNotEmpty(query.publishTimeBegin) || ObjectUtil.isNotEmpty(query.publishTimeEnd)) {
            predicate.and(QBulletin.bulletin.publishTime.between(query.publishTimeBegin, query.publishTimeEnd));
        }
        return predicate;
    }

    default Page<Bulletin> page(BulletinQuery query, Pageable pageable) {
        Predicate predicate = predicate(query);
        if (pageable == null) {
            return page(predicate, Sort.by(Sort.Direction.DESC, "publishTime"));
        }
        return page(predicate, pageable);
    }

}
