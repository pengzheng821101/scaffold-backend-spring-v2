package cn.edu.zsc.scaffold.module.supervise.api.rest;

import cn.edu.zsc.scaffold.module.supervise.domain.OperateLog;
import cn.edu.zsc.scaffold.module.supervise.query.OperateLogQuery;
import cn.edu.zsc.scaffold.module.supervise.service.OperateLogService;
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
 * 操作日志Controller
 *
 * @author pengzheng
 */
@AllArgsConstructor
@RestController
@RequestMapping("api/rest/operate-log")
public class OperateLogController {

    private final OperateLogService service;

    /**
     * 分页查询操作日志 hasAuthority('OPERATE_LOG_QUERY')
     *
     * @param query    查询表单
     * @param pageable 分页参数
     * @return 分页数据
     */
    @GetMapping
    @PreAuthorize("hasAuthority('OPERATE_LOG_QUERY')")
    public Page<OperateLog> page(
        OperateLogQuery query,
        @PageableDefault(
            sort = {"operateTime"},
            direction = Sort.Direction.DESC
        ) Pageable pageable
    ) {
        return service.page(query, pageable);
    }

}
