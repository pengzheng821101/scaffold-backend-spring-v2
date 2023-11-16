package cn.edu.zsc.scaffold.module.common.service;

import cn.edu.zsc.scaffold.exception.NotExistException;
import cn.edu.zsc.scaffold.module.common.repo.BaseRepo;
import org.springframework.transaction.annotation.Transactional;

import java.lang.reflect.ParameterizedType;
import java.util.Optional;

/**
 * @author pengzheng
 */
@Transactional
abstract public class BaseService<ENTITY, ID, REPO extends BaseRepo<ENTITY, ID>> {

    protected REPO repo;

    /**
     * 是否存在
     *
     * @param id 对象ID
     * @return 是否存在boolean
     */
    public boolean existsById(ID id) {
        return repo.existsById(id);
    }

    /**
     * 根据ID查找，一定存在，如果不存在，则抛出异常
     *
     * @param id id
     * @return ENTITY
     */
    public ENTITY getOne(ID id) {
        return repo.findById(id).orElseThrow(NotExistException::new);
    }

    /**
     * 根据ID查找
     *
     * @param id id
     * @return Optional
     */
    public Optional<ENTITY> findById(ID id) {
        return repo.findById(id);
    }

    /**
     * 保存
     *
     * @param entity 要保存的对象
     * @return 保存后的对象
     */
    public ENTITY save(ENTITY entity) {
        return repo.save(entity);
    }

    /**
     * 删除，hard-delete，从数据库真正删除
     *
     * @param entity 删除的对象
     */
    public ENTITY delete(ENTITY entity) {
        repo.delete(entity);
        return entity;
    }

    /**
     * 根据ID删除，如果不存在，则抛出异常
     *
     * @param id 要删除的ID
     */
    public ENTITY deleteById(ID id) {
        ENTITY entity = getOne(id);
        repo.delete(entity);
        return entity;
    }

    /**
     * 获取泛型类
     *
     * @return 泛型类Class对象
     */
    @SuppressWarnings("unchecked")
    protected Class<ENTITY> getEntityClass() {
        return (Class<ENTITY>) ((ParameterizedType) getClass()
            .getGenericSuperclass()).getActualTypeArguments()[0];
    }

    /**
     * 多个泛型类时，根据下标序号获取指定的泛型类
     *
     * @param index 泛型类的下标序号
     * @return 泛型类Class对象
     */
    @SuppressWarnings("unchecked")
    protected Class<ENTITY> getEntityClass(int index) {
        return (Class<ENTITY>) ((ParameterizedType) getClass()
            .getGenericSuperclass()).getActualTypeArguments()[index];
    }

    /**
     * 获取泛型ID类
     *
     * @return 泛型类Class对象
     */
    @SuppressWarnings("unchecked")
    protected Class<ID> getIdClass() {
        return (Class<ID>) ((ParameterizedType) getClass().getGenericSuperclass()).getActualTypeArguments()[1];
    }

    /**
     * 新建泛型类对象
     *
     * @return 新建泛型类对象
     */
    public ENTITY newObject() {
        try {
            return getEntityClass().getDeclaredConstructor().newInstance();
        } catch (ReflectiveOperationException e) {
            throw new RuntimeException(e);
        }
    }

    /**
     * 新建指定的泛型类对象
     *
     * @param index 泛型类的下标序号
     * @return 新建指定的泛型类对象
     */
    protected ENTITY newObject(int index) {
        try {
            return getEntityClass(index).getDeclaredConstructor().newInstance();
        } catch (ReflectiveOperationException e) {
            throw new RuntimeException(e);
        }
    }
}
