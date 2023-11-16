package cn.edu.zsc.scaffold.module.common.service;

import cn.edu.zsc.scaffold.module.common.domain.TreeEntity;
import cn.edu.zsc.scaffold.module.common.repo.TreeRepo;

import javax.annotation.PostConstruct;
import java.util.*;
import java.util.stream.Collectors;

/**
 * @author pengzheng
 */
abstract public class CacheTreeService<ENTITY extends TreeEntity, REPO extends TreeRepo<ENTITY, String>> extends BaseService<ENTITY, String, REPO> {

    protected final Map<String, ENTITY> map = new HashMap<>();

    @Override
    public boolean existsById(String id) {
        return map.containsKey(id);
    }

    @Override
    public ENTITY getOne(String id) {
        if (!map.containsKey(id)) {
            ENTITY entity = super.getOne(id);
            cache(entity);
        }
        return map.get(id);
    }

    @Override
    public Optional<ENTITY> findById(String id) {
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
        cache(entity);
        return saved;
    }

    @Override
    public ENTITY delete(ENTITY entity) {
        Set<ENTITY> set = subSet(entity);
        repo.deleteAll(set);
        set.forEach(node -> map.remove(node.id));
        if (entity.parentId != null) {
            map.get(entity.parentId).childIds.remove(entity.id);
        }
        return entity;
    }

    @Override
    public ENTITY deleteById(String id) {
        ENTITY entity = map.get(id);
        delete(entity);
        return entity;
    }

    /**
     * 初始化
     * 将所有的对象加载到缓存中
     */
    @PostConstruct
    public void init() {
        repo.findByOrderByParentId().forEach(this::cache);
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
        if (entity == null) return;
        // 如果map中已有该节点，则孩子节点保持不变，删除原父节点的孩子节点列表中对应的数据
        if(map.containsKey(entity.id)) {
            ENTITY node = map.get(entity.id);
            // 孩子节点保持不变
            entity.childIds = node.childIds;
            if(node.parentId != null && map.containsKey(node.parentId)) {
                map.get(node.parentId).childIds.remove(node.id);
            }
        } else {
            map.put(entity.id, entity);
            entity.childIds = new TreeSet<>();
        }
        List<ENTITY> path = path(entity);
        StringBuilder idPath = new StringBuilder();
        StringBuilder namePath = new StringBuilder();
        for (ENTITY node : path) {
            idPath.append(node.id).append("/");
            namePath.append(node.name).append("/");
        }
        entity.idPath = idPath.substring(0, idPath.length() - 1);
        entity.namePath = namePath.substring(0, namePath.length() - 1);
        if (entity.parentId != null && map.containsKey(entity.parentId)) {
            map.get(entity.parentId).childIds.add(entity.id);
        }
    }

    /**
     * 获取子树节点集合
     *
     * @param entity 子树根节点
     * @return 子树节点集合
     */
    protected Set<ENTITY> subSet(ENTITY entity) {
        Set<ENTITY> set = new HashSet<>();
        if (entity == null) return set;
        Stack<String> stack = new Stack<>();
        stack.push(entity.id);
        while (!stack.isEmpty()) {
            ENTITY node = map.get(stack.pop());
            if (node != null) {
                set.add(node);
                if (!node.childIds.isEmpty()) {
                    stack.addAll(node.childIds);
                }
            }
        }
        return set;
    }

    protected Set<ENTITY> sibling(ENTITY entity) {
        Set<ENTITY> set = new HashSet<>();
        if (entity == null || entity.parentId == null || !map.containsKey(entity.parentId)) return set;
        return map.get(entity.parentId).childIds.stream().map(map::get).collect(Collectors.toSet());
    }

    /**
     * 获取节点路径列表
     *
     * @param entity 节点
     * @return 路径列表
     */
    public List<ENTITY> path(ENTITY entity) {
        List<ENTITY> path = new LinkedList<>();
        while (entity != null) {
            path.add(0, entity);
            if (entity.parentId != null && map.containsKey(entity.parentId)) {
                entity = map.get(entity.parentId);
            } else {
                entity = null;
            }
        }
        return path;
    }
}
