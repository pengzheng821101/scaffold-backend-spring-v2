package cn.edu.zsc.scaffold.module.supervise.repo;

import cn.edu.zsc.scaffold.module.common.repo.BaseRepo;
import cn.edu.zsc.scaffold.module.supervise.domain.OnlineUser;
import cn.edu.zsc.scaffold.module.supervise.domain.QOnlineUser;
import cn.edu.zsc.scaffold.module.supervise.query.OnlineUserQuery;
import cn.hutool.core.util.ObjectUtil;
import com.querydsl.core.BooleanBuilder;
import com.querydsl.core.types.Predicate;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;

import java.util.List;
import java.util.Optional;

/**
 * 在线用户Repo
 *
 * @author pengzheng
 */
public interface OnlineUserRepo extends BaseRepo<OnlineUser, String> {

    default Predicate predicate(OnlineUserQuery query) {
        BooleanBuilder predicate = new BooleanBuilder();
        if (ObjectUtil.isNotEmpty(query.name)) {
            predicate.and(QOnlineUser.onlineUser.username.eq(query.name)
                .or(QOnlineUser.onlineUser.name.contains(query.name)));
        }
        if (ObjectUtil.isNotEmpty(query.deptName)) {
            predicate.and(QOnlineUser.onlineUser.deptName.eq(query.deptName));
        }
        if (ObjectUtil.isNotEmpty(query.ip)) {
            predicate.and(QOnlineUser.onlineUser.ip.eq(query.ip));
        }
        if (query.loginTimeBegin != null || query.loginTimeEnd != null) {
            predicate.and(QOnlineUser.onlineUser.loginTime.between(query.loginTimeBegin, query.loginTimeEnd));
        }
        return predicate;
    }

    default Page<OnlineUser> page(OnlineUserQuery query, Pageable pageable) {
        Predicate predicate = predicate(query);
        if (pageable == null) {
            return page(predicate, Sort.by(Sort.Direction.DESC, "loginTime"));
        }
        return page(predicate, pageable);
    }

    /**
     * 批量删除指定的OnlineUser
     *
     * @param sessionIds 会话ID集合
     */
    void deleteAllBySessionIdIn(List<String> sessionIds);

    /**
     * 根据用户名获取在线用户信息
     *
     * @param username 用户名
     * @return 在线用户
     */
    Optional<OnlineUser> findByUsername(String username);
}
