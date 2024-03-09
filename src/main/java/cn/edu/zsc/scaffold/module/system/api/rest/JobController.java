package cn.edu.zsc.scaffold.module.system.api.rest;

import cn.edu.zsc.scaffold.framework.security.UserDetailsImpl;
import cn.edu.zsc.scaffold.module.system.domain.Job;
import cn.edu.zsc.scaffold.module.system.domain.JobLog;
import cn.edu.zsc.scaffold.module.system.dto.JobDto;
import cn.edu.zsc.scaffold.module.system.query.JobLogQuery;
import cn.edu.zsc.scaffold.module.system.query.JobQuery;
import cn.edu.zsc.scaffold.module.system.service.JobService;
import lombok.AllArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.data.web.PageableDefault;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.*;

import javax.validation.Valid;
import java.util.Map;

/**
 * 定时任务Controller
 *
 * @author pengzheng
 */
@AllArgsConstructor
@RestController
@RequestMapping("api/rest/job")
public class JobController {

    private final JobService service;

    /**
     * 分页查询定时任务 hasAuthority('JOB_QUERY')
     *
     * @param query    查询表单
     * @param pageable 分页参数
     * @return 分页数据
     */
    @GetMapping
    @PreAuthorize("hasAuthority('JOB_QUERY')")
    public Page<Job> page(
        JobQuery query,
        @PageableDefault(
            sort = {"updateAt"},
            direction = Sort.Direction.DESC
        ) Pageable pageable
    ) {
        return service.page(query, pageable);
    }

    /**
     * 查询任务执行进度 hasAuthority('JOB_QUERY')
     *
     * @param progressKeys 进度Key集合，progressKey取名规则：对象名称-方法名称
     * @return 任务执行进度集合 [key, progress]
     */
    @GetMapping("/progress")
    @PreAuthorize("hasAuthority('JOB_QUERY')")
    public Map<String, Double> progress(
        @RequestParam String[] progressKeys
    ) {
        return service.progress(progressKeys);
    }

    /**
     * 创建任务 hasAuthority('JOB_CREATE')
     *
     * @param dto 表单数据
     * @return 新建的任务
     */
    @PostMapping
    @PreAuthorize("hasAuthority('JOB_CREATE')")
    public Job create(
        @RequestBody @Valid JobDto dto
    ) {
        return service.create(dto);
    }

    /**
     * 更新任务 hasAuthority('JOB_UPDATE')
     *
     * @param id  ID
     * @param dto 表单数据
     * @return 更新后的任务
     */
    @PatchMapping("/{id}")
    @PreAuthorize("hasAuthority('JOB_UPDATE')")
    public Job update(
        @PathVariable("id") Long id,
        @RequestBody @Valid JobDto dto
    ) {
        return service.update(dto, id);
    }

    /**
     * 切换任务状态 hasAuthority('JOB_UPDATE')
     *
     * @param id ID
     * @return 更新后任务
     */
    @PatchMapping("/{id}/toggle")
    @PreAuthorize("hasAuthority('JOB_UPDATE')")
    public Job toggle(
        @PathVariable("id") Long id
    ) {
        return service.toggle(id);
    }

    /**
     * 触发任务 hasAuthority('JOB_TRIGGER')
     *
     * @param userDetails 操作用户
     * @param id          ID
     * @return 更新后的任务
     */
    @PatchMapping("/{id}/trigger")
    @PreAuthorize("hasAuthority('JOB_TRIGGER')")
    public Boolean trigger(
        @AuthenticationPrincipal UserDetailsImpl userDetails,
        @PathVariable("id") Long id
    ) {
        return service.trigger(userDetails, id);
    }

    /**
     * 删除任务 hasAuthority('JOB_DELETE')
     *
     * @param id ID
     * @return 被删除的任务
     */
    @DeleteMapping("/{id}")
    @PreAuthorize("hasAuthority('JOB_DELETE')")
    public Job delete(
        @PathVariable("id") Long id
    ) {
        return service.delete(id);
    }

    /**
     * 分页查询任务执行记录 hasAuthority('JOB_LOG_QUERY')
     *
     * @param query    查询表单
     * @param pageable 分页参数
     * @return 分页数据
     */
    @GetMapping("/log")
    @PreAuthorize("hasAuthority('JOB_LOG_QUERY')")
    public Page<JobLog> pageLog(
        JobLogQuery query,
        @PageableDefault(
            sort = {"startTime"},
            direction = Sort.Direction.DESC
        ) Pageable pageable
    ) {
        return service.pageLog(query, pageable);
    }
}
