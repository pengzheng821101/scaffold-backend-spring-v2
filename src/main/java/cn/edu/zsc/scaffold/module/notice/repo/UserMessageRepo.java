package cn.edu.zsc.scaffold.module.notice.repo;

import cn.edu.zsc.scaffold.module.common.repo.BaseRepo;
import cn.edu.zsc.scaffold.module.notice.domain.QUserMessage;
import cn.edu.zsc.scaffold.module.notice.domain.UserMessage;
import cn.edu.zsc.scaffold.module.notice.query.UserMessageQuery;
import cn.hutool.core.util.ObjectUtil;
import com.querydsl.core.BooleanBuilder;
import com.querydsl.core.types.Predicate;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.time.LocalDateTime;
import java.util.Set;

/**
 * 用户消息Repo
 *
 * @author pengzheng
 */
public interface UserMessageRepo extends BaseRepo<UserMessage, UserMessage.Id> {

    default Predicate predicate(UserMessageQuery query) {
        BooleanBuilder predicate = new BooleanBuilder();
        if (ObjectUtil.isNotEmpty(query.userId)) {
            predicate.and(QUserMessage.userMessage.user.id.eq(query.userId));
        }
        if (ObjectUtil.isNotEmpty(query.title)) {
            predicate.and(QUserMessage.userMessage.message.title.contains(query.title));
        }
        if (ObjectUtil.isNotEmpty(query.types)) {
            predicate.and(QUserMessage.userMessage.message.type.in(query.types));
        }
        if (ObjectUtil.isNotEmpty(query.name)) {
            predicate.and(QUserMessage.userMessage.user.name.contains(query.name)
                .or(QUserMessage.userMessage.user.username.eq(query.name)));
        }
        if (ObjectUtil.isNotEmpty(query.system)) {
            predicate.and(QUserMessage.userMessage.message.system.eq(query.system));
        }
        if (ObjectUtil.isNotEmpty(query.read)) {
            predicate.and(QUserMessage.userMessage.read.eq(query.read));
        }
        if (ObjectUtil.isNotEmpty(query.createAtBegin) || ObjectUtil.isNotEmpty(query.createAtEnd)) {
            predicate.and(QUserMessage.userMessage.message.createAt.between(query.createAtBegin, query.createAtEnd));
        }
        return predicate;
    }

    default Page<UserMessage> page(UserMessageQuery query, Pageable pageable) {
        Predicate predicate = predicate(query);
        if (pageable == null) {
            return page(predicate, Sort.by(Sort.Direction.DESC, "message.id"));
        }
        return page(predicate, pageable);
    }

    int countByUserIdAndRead(Long userId, boolean read);

    @Modifying
    @Query("update UserMessage um set um.read = true, um.readTime = :readTime " +
        "where um.user.id = :userId and um.read = false")
    int markAsRead(@Param("userId") Long userId, @Param("readTime") LocalDateTime readTime);

    @Modifying
    @Query("update UserMessage um set um.read = true, um.readTime = :readTime " +
        "where um.user.id = :userId and um.message.id in (:messageIds) and um.read = false ")
    int markAsRead(@Param("userId") Long userId, @Param("messageIds") Set<Long> messageIds, @Param("readTime") LocalDateTime readTime);
}
