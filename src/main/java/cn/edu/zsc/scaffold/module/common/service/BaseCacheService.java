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
abstract public class BaseCacheService<ENTITY extends BaseEntity, REPO extends BaseRepo<ENTITY, Long>> extends BaseService<ENTITY, Long, REPO> {

    protected final Map<Long, ENTITY> map = new HashMap<>();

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
    public Collection<ENTITY> list() {
        return map.values();
    }

    /**
     * 根据ID查找，一定存在，如果不存在，则抛出异常
     *
     * @param id id
     * @return ENTITY
     */
    @Override
    public ENTITY getOne(Long id) {
        if (!map.containsKey(id)) {
            ENTITY entity = super.getOne(id);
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
    public ENTITY save(ENTITY entity) {
        ENTITY saved = repo.save(entity);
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
    protected void cache(ENTITY entity) {
        map.put(entity.getId(), entity);
    }
}
