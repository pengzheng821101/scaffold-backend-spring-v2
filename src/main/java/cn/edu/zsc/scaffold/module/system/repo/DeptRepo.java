package cn.edu.zsc.scaffold.module.system.repo;

import cn.edu.zsc.scaffold.module.common.repo.TreeRepo;
import cn.edu.zsc.scaffold.module.system.domain.Dept;
import cn.edu.zsc.scaffold.module.system.domain.QDept;
import cn.edu.zsc.scaffold.module.system.query.DeptQuery;
import cn.hutool.core.util.ObjectUtil;
import com.querydsl.core.BooleanBuilder;
import com.querydsl.core.types.Predicate;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;

/**
 * 部门Repo
 *
 * @author pengzheng
 */
public interface DeptRepo extends TreeRepo<Dept, String> {

    default Predicate predicate(DeptQuery query) {
        BooleanBuilder predicate = new BooleanBuilder();
        // 不返回自己
        if (ObjectUtil.isNotEmpty(query.parentId)) {
            predicate.and(QDept.dept.id.startsWith(query.parentId)).and(QDept.dept.id.ne(query.parentId));
        }
        if (ObjectUtil.isNotEmpty(query.enableState)) {
            predicate.and(QDept.dept.enableState.eq(query.enableState));
        }
        if (ObjectUtil.isNotEmpty(query.type)) {
            predicate.and(QDept.dept.type.eq(query.type));
        }
        if (ObjectUtil.isNotEmpty(query.name)) {
            predicate.and(QDept.dept.name.contains(query.name));
        }
        return predicate;
    }

    default Page<Dept> page(DeptQuery query, Pageable pageable) {
        Predicate predicate = predicate(query);
        if (pageable == null) {
            return page(predicate, Sort.by(Sort.Direction.ASC, "parentId"));
        }
        return page(predicate, pageable);
    }

}
