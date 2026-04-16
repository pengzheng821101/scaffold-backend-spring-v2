package cn.edu.zsc.scaffold.module.system.service;

import cn.edu.zsc.scaffold.exception.ConstraintException;
import cn.edu.zsc.scaffold.exception.NotExistException;
import cn.edu.zsc.scaffold.module.common.domain.EnableState;
import cn.edu.zsc.scaffold.module.common.service.CacheBaseService;
import cn.edu.zsc.scaffold.module.system.domain.Role;
import cn.edu.zsc.scaffold.module.system.repo.RoleRepo;
import cn.edu.zsc.scaffold.module.system.req.RoleReq;
import org.springframework.beans.BeanUtils;
import org.springframework.stereotype.Service;

import java.util.HashMap;
import java.util.Map;

/**
 * 角色Service
 *
 * @author pengzheng
 */
@Service
public class RoleService extends CacheBaseService<Role, RoleRepo> {

    /**
     * 内置角色缓存
     */
    private final Map<Role.Type, Role> typeMap = new HashMap<>();

    public RoleService(RoleRepo repo) {
        this.repo = repo;
    }

    /**
     * 将对象添加到缓存中
     *
     * @param role 添加到缓存的对象
     */
    @Override
    protected void cache(Role role) {
        super.cache(role);
        if (role.type != Role.Type.自定义) {
            typeMap.put(role.getType(), role);
        }
    }

    /**
     * 用于单元测试时，清空缓存数据
     */
    @Override
    public void clearCache() {
        super.clearCache();
        typeMap.clear();
    }

    /**
     * 根据type查找，一定存在，如果不存在，则抛出异常
     *
     * @param type Role.Type 枚举值
     * @return Role对象
     */
    public Role getOne(Role.Type type) {
        if (!typeMap.containsKey(type)) {
            Role role = repo.findByType(type).orElseThrow(NotExistException::new);
            cache(role);
        }
        return typeMap.get(type);
    }

    /**
     * 新建自定义角色
     *
     * @param req 角色表单数据
     * @return 新建的角色
     */
    public Role create(RoleReq req) {
        if (repo.existsByName(req.name)) {
            throw new ConstraintException("名称", req.name, "角色名称已存在");
        }
        Role role = newObject();
        BeanUtils.copyProperties(req, role);
        return save(role);
    }

    /**
     * 更新角色，系统内置角色只能修改备注和权限列表
     *
     * @param req 角色表单数据
     * @return 被更新的角色
     */
    public Role update(RoleReq req, Long id) {
        Role role = getOne(id);
        if (role.type == Role.Type.自定义) {
            if (!role.name.equals(req.name) && repo.existsByName(req.name)) {
                throw new ConstraintException("名称", req.name, "角色名称已存在");
            }
            BeanUtils.copyProperties(req, role);
        } else {
            role.remark = req.remark;
            role.authorities = req.authorities;
        }
        return save(role);
    }

    /**
     * 切换角色状态
     *
     * @param id 角色id
     * @return 被更新的角色
     */
    public Role toggle(Long id) {
        Role role = getOne(id);
        role.enableState = role.enableState == EnableState.停用 ? EnableState.启用 : EnableState.停用;
        return save(role);
    }
}
