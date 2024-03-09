package cn.edu.zsc.scaffold.module.system.api.rest;

import cn.edu.zsc.scaffold.framework.log.Log;
import cn.edu.zsc.scaffold.module.system.domain.Dept;
import cn.edu.zsc.scaffold.module.system.dto.DeptCreateDto;
import cn.edu.zsc.scaffold.module.system.dto.DeptUpdateDto;
import cn.edu.zsc.scaffold.module.system.query.DeptQuery;
import cn.edu.zsc.scaffold.module.system.service.DeptService;
import cn.edu.zsc.scaffold.module.system.vo.DeptVo;
import lombok.AllArgsConstructor;
import org.springframework.data.domain.*;
import org.springframework.data.web.PageableDefault;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import javax.validation.Valid;
import java.util.Collection;
import java.util.List;
import java.util.stream.Collectors;

/**
 * 部门Controller
 *
 * @author pengzheng
 */
@AllArgsConstructor
@RestController
@RequestMapping("api/rest/dept")
public class DeptController {

    private final DeptService service;

    /**
     * 返回所有部门列表 hasAuthority('DEPT_QUERY')
     * 适合部门数不多的情况下，返回所有部门，有前端完成查询过滤工作
     *
     * @return 部门列表
     */
    @GetMapping("all")
    @PreAuthorize("hasAuthority('DEPT_QUERY')")
    public Collection<DeptVo> list() {
        return service.list().stream().map(DeptVo::from).collect(Collectors.toList());
    }

    /**
     * 模糊查询部门，最多返回5条数据
     * 适合部门数较多的情况下
     *
     * @param query 查询参数
     * @return 部门列表
     */
    @GetMapping("fuzzy")
    @PreAuthorize("hasAnyAuthority('USER_CREATE', 'USER_UPDATE')")
    public Collection<DeptVo> fuzzyQuery(DeptQuery query) {
        return service.list(query).stream().map(DeptVo::from).collect(Collectors.toList());
    }

    /**
     * 分页查询部门信息 hasAuthority('DEPT_QUERY')
     * 适合部门数较多的情况下
     *
     * @return 分页部门信息
     */
    @GetMapping
    @PreAuthorize("hasAuthority('DEPT_QUERY')")
    public Page<DeptVo> page(DeptQuery query, @PageableDefault(sort = {"parentId"}, direction = Sort.Direction.ASC) Pageable pageable) {
        Page<Dept> page = service.page(query, pageable);
        List<DeptVo> content = page.getContent().stream().map(DeptVo::from).collect(Collectors.toList());
        return new PageImpl<>(content, PageRequest.of(page.getNumber(), page.getSize()), page.getTotalElements());
    }

    /**
     * 新建部门 hasAuthority('DEPT_CREATE')
     *
     * @param dto 表单数据
     * @return Dept 新建的管理部门
     */
    @PostMapping
    @PreAuthorize("hasAuthority('DEPT_CREATE')")
    @Log(module = "部门", action = Log.Action.新增)
    public DeptVo create(@RequestBody @Valid DeptCreateDto dto) {
        return DeptVo.from(service.create(dto));
    }

    /**
     * 更新部门 hasAuthority('DEPT_UPDATE')
     *
     * @param dto 表单数据
     * @param id  ID
     * @return Dept 更新后的部门
     */
    @PatchMapping("{id}")
    @PreAuthorize("hasAuthority('DEPT_UPDATE')")
    @Log(module = "部门", action = Log.Action.更新)
    public DeptVo update(@RequestBody @Valid DeptUpdateDto dto, @PathVariable("id") String id) {
        return DeptVo.from(service.update(dto, id));
    }

    /**
     * 切换部门"启动/停用"状态 hasAuthority('DEPT_DELETE')
     *
     * @param id ID
     * @return Dept 更新后的部门
     */
    @PatchMapping("{id}/toggle")
    @PreAuthorize("hasAuthority('DEPT_DELETE')")
    @Log(module = "部门", action = Log.Action.启用停用)
    public DeptVo toggle(@PathVariable("id") String id) {
        return DeptVo.from(service.toggle(id));
    }

}
