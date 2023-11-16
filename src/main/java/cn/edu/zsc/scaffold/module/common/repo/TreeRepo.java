package cn.edu.zsc.scaffold.module.common.repo;

import cn.edu.zsc.scaffold.module.common.domain.TreeEntity;
import org.springframework.data.repository.NoRepositoryBean;

import java.util.List;

/**
 * @author pengzheng
 */
@NoRepositoryBean
public interface TreeRepo<ENTITY extends TreeEntity, ID> extends BaseRepo<ENTITY, ID> {

    List<ENTITY> findByOrderByParentId();

}
