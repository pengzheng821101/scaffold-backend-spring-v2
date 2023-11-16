package cn.edu.zsc.scaffold.module.system.api.rest;

import cn.edu.zsc.scaffold.framework.log.Log;
import cn.edu.zsc.scaffold.module.system.domain.Role;
import cn.edu.zsc.scaffold.module.system.dto.RoleDto;
import cn.edu.zsc.scaffold.module.system.service.RoleService;
import lombok.AllArgsConstructor;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.Collection;

/**
 * 角色Controller
 *
 * @author pengzheng
 */
@AllArgsConstructor
@RestController
@RequestMapping("api/rest/role")
public class RoleController {

    private final RoleService service;

    /**
     * 返回所有角色列表 hasAuthority('ROLE_QUERY')
     *
     * @return 所有角色列表
     */
    @GetMapping("all")
    @PreAuthorize("hasAuthority('ROLE_QUERY')")
    public Collection<Role> list() {
        return service.list();
    }

    /**
     * 新建自定义角色 hasAuthority('ROLE_CREATE')
     *
     * @param dto 表单数据
     * @return Role 新建的自定义角色
     */
    @PostMapping
    @PreAuthorize("hasAuthority('ROLE_CREATE')")
    @Log(module = "角色", action = Log.Action.新增)
    public Role create(
        @RequestBody RoleDto dto
    ) {
        return service.create(dto);
    }

    /**
     * 更新角色 hasAuthority('ROLE_UPDATE')
     *
     * @param dto 表单数据
     * @param id  ID
     * @return Role 更新后的角色
     */
    @PatchMapping("/{id}")
    @PreAuthorize("hasAuthority('ROLE_UPDATE')")
    @Log(module = "角色", action = Log.Action.更新)
    public Role update(
        @RequestBody RoleDto dto,
        @PathVariable("id") Long id

    ) {
        return service.update(dto, id);
    }

    /**
     * 切换角色"启动/禁用"状态 hasAuthority('ROLE_DELETE')
     *
     * @param id ID
     * @return Role 更新后的角色
     */
    @PatchMapping("{id}/toggle")
    @PreAuthorize("hasAuthority('ROLE_DELETE')")
    @Log(module = "角色", action = Log.Action.启用停用)
    public Role toggle(
        @PathVariable("id") Long id
    ) {
        return service.toggle(id);
    }

}
