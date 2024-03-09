package cn.edu.zsc.scaffold.module.system.api.rest;

import cn.edu.zsc.scaffold.framework.log.Log;
import cn.edu.zsc.scaffold.module.system.domain.User;
import cn.edu.zsc.scaffold.module.system.dto.UserCreateDto;
import cn.edu.zsc.scaffold.module.system.dto.UserUpdateDto;
import cn.edu.zsc.scaffold.module.system.dto.UserUpdatePasswordDto;
import cn.edu.zsc.scaffold.module.system.query.UserQuery;
import cn.edu.zsc.scaffold.module.system.service.UserService;
import cn.edu.zsc.scaffold.module.system.vo.UserVo;
import lombok.AllArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.domain.*;
import org.springframework.data.web.PageableDefault;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import javax.validation.Valid;
import java.util.List;
import java.util.stream.Collectors;

/**
 * 用户Controller
 *
 * @author pengzheng
 */
@Slf4j
@AllArgsConstructor
@RestController
@RequestMapping("api/rest/user")
public class UserController {

    private final UserService service;

    /**
     * 分页查询用户信息 hasAuthority('USER_QUERY')
     *
     * @param query    查询表单
     * @param pageable 分页
     * @return 分页用户信息
     */
    @GetMapping
    @PreAuthorize("hasAuthority('USER_QUERY')")
    public Page<UserVo> page(
            UserQuery query,
            @PageableDefault(
                    sort = {"updateAt"},
                    direction = Sort.Direction.DESC
            ) Pageable pageable
    ) {
        Page<User> page = service.page(query, pageable);
        List<UserVo> content = page.getContent().stream().map(UserVo::from).collect(Collectors.toList());
        return new PageImpl<>(content, PageRequest.of(page.getNumber(), page.getSize()), page.getTotalElements());
    }

    /**
     * 新建用户 hasAuthority('USER_CREATE')
     *
     * @param dto 表单数据
     * @return 新建的用户信息
     */
    @PostMapping
    @PreAuthorize("hasAuthority('USER_CREATE')")
    public UserVo create(
            @RequestBody @Valid UserCreateDto dto
    ) {
        return UserVo.from(service.create(dto));
    }

    /**
     * 更新用户 hasAuthority('USER_UPDATE')
     *
     * @param id  ID
     * @param dto 表单数据
     * @return 更新后的用户
     */
    @PatchMapping("{id}")
    @PreAuthorize("hasAuthority('USER_UPDATE')")
    public UserVo update(
            @PathVariable("id") Long id,
            @RequestBody @Valid UserUpdateDto dto
    ) {
        return UserVo.from(service.update(dto, id));
    }

    /**
     * 更新用户密码 hasAuthority('USER_UPDATE')
     *
     * @param id       ID
     * @param dto 新密码
     */
    @PatchMapping("{id}/update-password")
    @PreAuthorize("hasAuthority('USER_UPDATE')")
    public void updatePassword(
        @PathVariable("id") Long id,
        @RequestBody @Valid UserUpdatePasswordDto dto
    ) {
        service.updatePassword(dto, id);
    }

    /**
     * 切换用户"启动/禁用"状态 hasAuthority('USER_DELETE')
     *
     * @param id ID
     * @return Dept 更新后的用户
     */
    @PatchMapping("{id}/toggle")
    @PreAuthorize("hasAuthority('USER_DELETE')")
    @Log(module = "用户", action = Log.Action.启用停用)
    public UserVo toggle(
            @PathVariable("id") Long id
    ) {
        return UserVo.from(service.toggle(id));
    }

}
