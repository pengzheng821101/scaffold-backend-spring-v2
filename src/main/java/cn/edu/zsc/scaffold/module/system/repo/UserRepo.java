package cn.edu.zsc.scaffold.module.system.repo;

import cn.edu.zsc.scaffold.module.common.repo.BaseRepo;
import cn.edu.zsc.scaffold.module.system.domain.Identity;
import cn.edu.zsc.scaffold.module.system.domain.QUser;
import cn.edu.zsc.scaffold.module.system.domain.User;
import cn.edu.zsc.scaffold.module.system.query.UserQuery;
import cn.hutool.core.util.ObjectUtil;
import com.querydsl.core.BooleanBuilder;
import com.querydsl.core.types.Predicate;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.data.jpa.repository.EntityGraph;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.Optional;

/**
 * 用户Repo
 *
 * @author pengzheng
 */
public interface UserRepo extends BaseRepo<User, Long> {

    default Predicate predicate(UserQuery query) {
        BooleanBuilder predicate = new BooleanBuilder();
        if (ObjectUtil.isNotEmpty(query.username)) {
            predicate.and(QUser.user.username.eq(query.username));
        }
        if (ObjectUtil.isNotEmpty(query.name)) {
            predicate.and(QUser.user.name.contains(query.name));
        }
        if (ObjectUtil.isNotEmpty(query.phone)) {
            predicate.and(QUser.user.phone.eq(query.phone));
        }
        if (ObjectUtil.isNotEmpty(query.email)) {
            predicate.and(QUser.user.email.eq(query.email));
        }
        if (ObjectUtil.isNotEmpty(query.enableState)) {
            predicate.and(QUser.user.enableState.eq(query.enableState));
        }
        if (ObjectUtil.isNotEmpty(query.roleIds)) {
            predicate.and(QUser.user.identities.any().role.id.in(query.roleIds));
        }
        if (ObjectUtil.isNotEmpty(query.deptIds)) {
            predicate.and(QUser.user.identities.any().dept.id.in(query.deptIds));
        }
        return predicate;
    }

    default Page<User> page(UserQuery query, Pageable pageable) {
        Predicate predicate = predicate(query);
        if (pageable == null) {
            return page(predicate, Sort.by(Sort.Direction.DESC, "updateAt"));
        }
        return page(predicate, pageable);
    }

    Boolean existsByUsername(String username);

    Boolean existsByPhone(String phone);

    Boolean existsByEmail(String email);

    @EntityGraph(attributePaths = {"identity.dept", "identity.role.authorities"})
    Optional<User> findByUsername(String username);

    @EntityGraph(attributePaths = {"identity.dept", "identity.role.authorities"})
    Optional<User> findByPhone(String phone);

    @EntityGraph(attributePaths = {"identity.dept", "identity.role.authorities"})
    Optional<User> findByEmail(String email);

    @Modifying
    @Query(value = "update User u set u.identity.dept = :#{#identity.dept}, " +
        "u.identity.role = :#{#identity.role} where u.id = :id")
    void updateIdentity(@Param("identity") Identity identity, @Param("id") Long id);

}
