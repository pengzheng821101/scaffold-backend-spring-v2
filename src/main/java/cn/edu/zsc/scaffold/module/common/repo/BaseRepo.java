package cn.edu.zsc.scaffold.module.common.repo;

import com.google.common.collect.Lists;
import com.querydsl.core.types.Predicate;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageImpl;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.querydsl.QuerydslPredicateExecutor;
import org.springframework.data.repository.NoRepositoryBean;

/**
 * @author pengzheng
 */
@NoRepositoryBean
public interface BaseRepo<E, I> extends JpaRepository<E, I>, QuerydslPredicateExecutor<E> {

    default Iterable<E> list(Predicate predicate, Sort sort) {
        return findAll(predicate, sort);
    }

    default Page<E> page(Predicate predicate, Sort sort) {
        return new PageImpl<>(
            Lists.newArrayList(findAll(predicate, sort)));
    }

    default Page<E> page(Predicate predicate, Pageable pageable) {
        return findAll(predicate, pageable);
    }

}
