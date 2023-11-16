package cn.edu.zsc.scaffold.module.common.service;

import cn.edu.zsc.scaffold.module.common.domain.EnumEntity;
import cn.edu.zsc.scaffold.module.common.repo.BaseRepo;

import javax.annotation.PostConstruct;
import java.util.Collection;
import java.util.HashMap;
import java.util.Map;
import java.util.Optional;

/**
 * @author pengzheng
 */
abstract public class CacheEnumService<ENTITY extends EnumEntity<ID>,
        ID extends Enum<ID>,
        REPO extends BaseRepo<ENTITY, ID>> extends BaseService<ENTITY, ID, REPO> {

    protected final Map<ID, ENTITY> map = new HashMap<>();

    @Override
    public boolean existsById(ID id) {
        return map.containsKey(id);
    }

    @Override
    public ENTITY getOne(ID id) {
        if (!map.containsKey(id)) {
            ENTITY entity = super.getOne(id);
            cache(entity);
        }
        return map.get(id);
    }

    @Override
    public Optional<ENTITY> findById(ID id) {
        if (!map.containsKey(id)) {
            Optional<ENTITY> optional = super.findById(id);
            optional.ifPresent(this::cache);
            return optional;
        }
        return Optional.of(map.get(id));
    }

    @Override
    public ENTITY save(ENTITY entity) {
        ENTITY saved = repo.save(entity);
        cache(saved);
        return saved;
    }

    @Override
    public ENTITY delete(ENTITY entity) {
        super.delete(entity);
        map.remove(entity.id);
        return entity;
    }

    @Override
    public ENTITY deleteById(ID id) {
        ENTITY entity = super.deleteById(id);
        map.remove(entity.id);
        return entity;
    }

    /**
     * 初始化
     * 将所有的对象加载到缓存中
     */
    @PostConstruct
    public void init() {
        Class<ID> enumType = getIdClass();
        for(ID id: enumType.getEnumConstants()) {
            if(!repo.existsById(id)) {
                ENTITY entity = newObject();
                entity.id = id;
                repo.save(entity);
            }
        }
        repo.findAll().forEach(this::cache);
    }

    /**
     * 返回所有对象
     *
     * @return Collection<ENTITY> 对象集合
     */
    public Collection<ENTITY> list() {
        return map.values();
    }

    /**
     * 用于单元测试时，清空缓存数据
     */
    public void clearCache() {
        map.clear();
    }

    /**
     * 将对象添加到缓存中
     *
     * @param entity 添加到缓存的对象
     */
    protected void cache(ENTITY entity) {
        map.put(entity.getId(), entity);
    }
}
