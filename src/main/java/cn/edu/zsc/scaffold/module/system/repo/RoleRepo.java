package cn.edu.zsc.scaffold.module.system.repo;

import cn.edu.zsc.scaffold.module.common.repo.BaseRepo;
import cn.edu.zsc.scaffold.module.system.domain.Role;
import org.springframework.data.jpa.repository.EntityGraph;
import org.springframework.lang.NonNull;

import java.util.List;
import java.util.Optional;

/**
 * 角色Repo
 *
 * @author pengzheng
 */
public interface RoleRepo extends BaseRepo<Role, Long> {

    @Override
    @NonNull
    @EntityGraph(attributePaths = {"authorities"})
    List<Role> findAll();

    @EntityGraph(attributePaths = {"authorities"})
    Optional<Role> findByType(Role.Type type);

    Boolean existsByName(String name);

}
