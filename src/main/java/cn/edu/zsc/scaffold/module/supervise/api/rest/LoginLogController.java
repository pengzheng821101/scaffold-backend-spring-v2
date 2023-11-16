package cn.edu.zsc.scaffold.module.supervise.api.rest;

import cn.edu.zsc.scaffold.module.supervise.domain.LoginLog;
import cn.edu.zsc.scaffold.module.supervise.query.LoginLogQuery;
import cn.edu.zsc.scaffold.module.supervise.service.LoginLogService;
import lombok.AllArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.data.web.PageableDefault;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * 登录日志Controller
 *
 * @author pengzheng
 */
@AllArgsConstructor
@RestController
@RequestMapping("api/rest/login-log")
public class LoginLogController {

    private final LoginLogService service;

    /**
     * 分页查询登录记录 hasAuthority('LOGIN_LOG_QUERY')
     *
     * @param query    查询表单
     * @param pageable 分页参数
     * @return 分页数据
     */
    @GetMapping
    @PreAuthorize("hasAuthority('LOGIN_LOG_QUERY')")
    public Page<LoginLog> page(
        LoginLogQuery query,
        @PageableDefault(
            sort = {"loginTime"},
            direction = Sort.Direction.DESC
        ) Pageable pageable
    ) {
        return service.page(query, pageable);
    }

}
