package cn.edu.zsc.scaffold.module.supervise.api.rest;

import cn.edu.zsc.scaffold.module.supervise.domain.OnlineUser;
import cn.edu.zsc.scaffold.module.supervise.query.OnlineUserQuery;
import cn.edu.zsc.scaffold.module.supervise.service.OnlineUserService;
import lombok.AllArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.data.web.PageableDefault;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

/**
 * 在线用户Controller
 *
 * @author pengzheng
 */
@AllArgsConstructor
@RestController
@RequestMapping("api/rest/online-user")
public class OnlineUserController {

    private final OnlineUserService service;

    /**
     * 分页查询在线用户 hasAuthority('ONLINE_USER_QUERY')
     *
     * @param query    查询表单
     * @param pageable 分页参数
     * @return 分页数据
     */
    @GetMapping
    @PreAuthorize("hasAuthority('ONLINE_USER_QUERY')")
    public Page<OnlineUser> page(
        OnlineUserQuery query,
        @PageableDefault(
            sort = {"loginTime"},
            direction = Sort.Direction.DESC
        ) Pageable pageable
    ) {
        return service.page(query, pageable);
    }

    /**
     * 强退用户 hasAuthority('ONLINE_USER_DELETE')
     *
     * @param username 用户名
     * @return 已强退的在线用户
     */
    @DeleteMapping("{username}")
    @PreAuthorize("hasAuthority('ONLINE_USER_DELETE')")
    public OnlineUser forceLogout(
        @PathVariable("username") String username
    ) {
        return service.forceLogout(username);
    }

}
