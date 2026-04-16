package cn.edu.zsc.scaffold.module.system.service;

import cn.edu.zsc.scaffold.exception.ConstraintException;
import cn.edu.zsc.scaffold.module.common.domain.EnableState;
import cn.edu.zsc.scaffold.module.common.service.CacheTreeService;
import cn.edu.zsc.scaffold.module.system.domain.Dept;
import cn.edu.zsc.scaffold.module.system.query.DeptQuery;
import cn.edu.zsc.scaffold.module.system.repo.DeptRepo;
import cn.edu.zsc.scaffold.module.system.req.DeptCreateReq;
import cn.edu.zsc.scaffold.module.system.req.DeptUpdateReq;
import org.springframework.beans.BeanUtils;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import java.util.Collection;

/**
 * 部门Service
 *
 * @author pengzheng
 */
@Service
public class DeptService extends CacheTreeService<Dept, DeptRepo> {

    public DeptService(DeptRepo repo) {
        this.repo = repo;
    }

    /**
     * 模糊查询，最多返回5条数据 TODO：可尝试从缓存中查询
     *
     * @return 部门列表
     */
    public Collection<Dept> list(DeptQuery query) {
        return repo.page(query, PageRequest.of(0, 5)).getContent();
    }

    /**
     * 分页查询部门
     *
     * @param query    查询表单
     * @param pageable 分页参数
     * @return Page<Dept> 部门分页数据
     */
    public Page<Dept> page(DeptQuery query, Pageable pageable) {
        return repo.page(query, pageable);
    }

    /**
     * 新增部门，需校验部门编号
     *
     * @param req 新增部门表单数据
     * @return 被新增的部门
     */
    public Dept create(DeptCreateReq req) {
        if (existsById(req.id)) {
            throw new ConstraintException("部门编号", req.id, "部门编号已存在");
        }
        if (!existsById(req.parentId)) {
            throw new ConstraintException("父部门编号", req.parentId, "父部门编号不存在");
        }
        if (req.parentId.startsWith(req.id)) {
            throw new ConstraintException("部门编号", req.id, "部门编号不符合命名规则，请以父部门编号作为前缀");
        }

        Dept dept = new Dept();
        BeanUtils.copyProperties(req, dept);
        sibling(dept).forEach(node -> {
            if(node.name.equals(req.name)) {
                throw new ConstraintException("部门名称", req.name, "部门名称不符合命名规则，已存在同名同级的部门");
            }
        });
        return save(dept);
    }

    /**
     * 更新管理部门
     *
     * @param req 更新部门表单数据
     * @param id  部门id
     * @return 被更新的部门
     */
    public Dept update(DeptUpdateReq req, String id) {
        Dept dept = getOne(id);
        sibling(dept).forEach(node -> {
            if(!node.id.equals(id) && node.name.equals(req.name)) {
                throw new ConstraintException("部门名称", req.name, "部门名称不符合命名规则，已存在同名同级的部门");
            }
        });
        BeanUtils.copyProperties(req, dept);
        return save(dept);
    }

    /**
     * 切换部门状态
     *
     * @param id 部门id
     * @return 被更新的部门
     */
    public Dept toggle(String id) {
        Dept dept = getOne(id);
        dept.enableState = dept.enableState == EnableState.停用 ? EnableState.启用 : EnableState.停用;
        return save(dept);
    }

}

