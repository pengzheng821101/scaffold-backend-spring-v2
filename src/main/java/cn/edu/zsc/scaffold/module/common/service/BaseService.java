package cn.edu.zsc.scaffold.module.common.service;

import cn.edu.zsc.scaffold.exception.ApiException;
import cn.edu.zsc.scaffold.exception.NotExistException;
import cn.edu.zsc.scaffold.module.common.repo.BaseRepo;
import org.springframework.transaction.annotation.Transactional;

import java.lang.reflect.ParameterizedType;
import java.util.Optional;

/**
 * @author pengzheng
 */
@Transactional
public abstract class BaseService<E, I, R extends BaseRepo<E, I>> {

    protected R repo;

    /**
     * 是否存在
     *
     * @param id 对象ID
     * @return 是否存在boolean
     */
    public boolean existsById(I id) {
        return repo.existsById(id);
    }

    /**
     * 根据ID查找，一定存在，如果不存在，则抛出异常
     *
     * @param id id
     * @return ENTITY
     */
    public E getOne(I id) {
        return repo.findById(id).orElseThrow(NotExistException::new);
    }

    /**
     * 根据ID查找
     *
     * @param id id
     * @return Optional
     */
    public Optional<E> findById(I id) {
        return repo.findById(id);
    }

    /**
     * 保存
     *
     * @param entity 要保存的对象
     * @return 保存后的对象
     */
    public E save(E entity) {
        return repo.save(entity);
    }

    /**
     * 删除，hard-delete，从数据库真正删除
     *
     * @param entity 删除的对象
     */
    public E delete(E entity) {
        repo.delete(entity);
        return entity;
    }

    /**
     * 根据ID删除，如果不存在，则抛出异常
     *
     * @param id 要删除的ID
     */
    public E deleteById(I id) {
        E entity = getOne(id);
        repo.delete(entity);
        return entity;
    }

    /**
     * 获取泛型类
     *
     * @return 泛型类Class对象
     */
    @SuppressWarnings("unchecked")
    protected Class<E> getEntityClass() {
        return (Class<E>) ((ParameterizedType) getClass()
            .getGenericSuperclass()).getActualTypeArguments()[0];
    }

    /**
     * 多个泛型类时，根据下标序号获取指定的泛型类
     *
     * @param index 泛型类的下标序号
     * @return 泛型类Class对象
     */
    @SuppressWarnings("unchecked")
    protected Class<E> getEntityClass(int index) {
        return (Class<E>) ((ParameterizedType) getClass()
            .getGenericSuperclass()).getActualTypeArguments()[index];
    }

    /**
     * 获取泛型ID类
     *
     * @return 泛型类Class对象
     */
    @SuppressWarnings("unchecked")
    protected Class<I> getIdClass() {
        return (Class<I>) ((ParameterizedType) getClass().getGenericSuperclass()).getActualTypeArguments()[1];
    }

    /**
     * 新建泛型类对象
     *
     * @return 新建泛型类对象
     */
    public E newObject() {
        try {
            return getEntityClass().getDeclaredConstructor().newInstance();
        } catch (ReflectiveOperationException e) {
            throw new ApiException(e);
        }
    }

    /**
     * 新建指定的泛型类对象
     *
     * @param index 泛型类的下标序号
     * @return 新建指定的泛型类对象
     */
    protected E newObject(int index) {
        try {
            return getEntityClass(index).getDeclaredConstructor().newInstance();
        } catch (ReflectiveOperationException e) {
            throw new ApiException(e);
        }
    }
}
