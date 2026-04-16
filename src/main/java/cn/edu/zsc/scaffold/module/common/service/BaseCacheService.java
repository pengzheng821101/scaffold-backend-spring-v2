package cn.edu.zsc.scaffold.module.common.service;

import cn.edu.zsc.scaffold.module.common.domain.BaseEntity;
import cn.edu.zsc.scaffold.module.common.repo.BaseRepo;

import javax.annotation.PostConstruct;
import java.util.Collection;
import java.util.HashMap;
import java.util.Map;

/**
 * @author pengzheng
 */
public abstract class BaseCacheService<E extends BaseEntity, R extends BaseRepo<E, Long>> extends BaseService<E, Long, R> {

    protected final Map<Long, E> map = new HashMap<>();

    /**
     * 初始化
     * 将所有的对象加载到缓存中
     */
    @PostConstruct
    public void init() {
        repo.findAll().forEach(this::cache);
    }

    /**
     * 返回所有对象
     *
     * @return Collection<ENTITY> 对象集合
     */
    public Collection<E> list() {
        return map.values();
    }

    /**
     * 根据ID查找，一定存在，如果不存在，则抛出异常
     *
     * @param id id
     * @return ENTITY
     */
    @Override
    public E getOne(Long id) {
        if (!map.containsKey(id)) {
            E entity = super.getOne(id);
            cache(entity);
        }
        return map.get(id);
    }

    /**
     * 保存
     *
     * @param entity 要保存的对象
     * @return 保存后的对象
     */
    @Override
    public E save(E entity) {
        E saved = repo.save(entity);
        cache(saved);
        return saved;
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
    protected void cache(E entity) {
        map.put(entity.getId(), entity);
    }
}
