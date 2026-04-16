package cn.edu.zsc.scaffold.module.notice.api.rest;


import cn.edu.zsc.scaffold.framework.security.UserDetailsImpl;
import cn.edu.zsc.scaffold.module.notice.domain.Bulletin;
import cn.edu.zsc.scaffold.module.notice.query.BulletinQuery;
import cn.edu.zsc.scaffold.module.notice.req.BulletinReq;
import cn.edu.zsc.scaffold.module.notice.service.BulletinService;
import lombok.AllArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.data.web.PageableDefault;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.*;

import java.util.EnumSet;

/**
 * 公告Controller
 *
 * @author pengzheng
 */
@AllArgsConstructor
@RestController
@RequestMapping("api/rest/bulletin")
public class BulletinController {

    private final BulletinService service;

    /**
     * 普通用户查看公告详情
     *
     * @param id ID
     * @return 公告
     */
    @GetMapping("/self/{id}")
    public Bulletin selfDetail(
        @PathVariable("id") Long id
    ) {
        return service.detail(id, Bulletin.State.已发布);
    }

    /**
     * 普通用户分页查询公告
     *
     * @param query    查询表单
     * @param pageable 分页参数
     * @return 分页数据
     */
    @GetMapping("self")
    public Page<Bulletin> selfPage(
        BulletinQuery query,
        @PageableDefault(
            sort = {"top", "updateAt"},
            direction = Sort.Direction.DESC
        ) Pageable pageable
    ) {
        query.states = EnumSet.of(Bulletin.State.已发布);
        return service.page(query, pageable);
    }

    /**
     * 管理查询公告详情
     *
     * @param id ID
     * @return 公告
     */
    @GetMapping("/{id}")
    @PreAuthorize("hasAuthority('BULLETIN_QUERY')")
    public Bulletin detail(
        @PathVariable("id") Long id
    ) {
        return service.detail(id, null);
    }

    /**
     * 管理员分页查询公告
     *
     * @param query    查询参数
     * @param pageable 分页参数
     * @return 分页数据
     */
    @GetMapping
    @PreAuthorize("hasAuthority('BULLETIN_QUERY')")
    public Page<Bulletin> page(
        BulletinQuery query,
        @PageableDefault(
            sort = {"top", "updateAt"},
            direction = Sort.Direction.DESC
        ) Pageable pageable
    ) {
        return service.page(query, pageable);
    }

    /**
     * 创建公告
     *
     * @param userDetails 操作用户
     * @param req         表单数据
     * @return 公告
     */
    @PostMapping
    @PreAuthorize("hasAuthority('BULLETIN_CREATE')")
    public Bulletin create(
        @AuthenticationPrincipal UserDetailsImpl userDetails,
        @RequestBody BulletinReq req
    ) {
        return service.create(userDetails, req);
    }

    /**
     * 更新公告，只能修改"编辑中"或"已发布"的公告，"已发布"的公告修改后会改为"编辑中"
     *
     * @param userDetails 操作用户
     * @param req         表单数据
     * @param id          ID
     * @return 公告
     */
    @PatchMapping("/{id}")
    @PreAuthorize("hasAuthority('BULLETIN_UPDATE')")
    public Bulletin update(
        @AuthenticationPrincipal UserDetailsImpl userDetails,
        @RequestBody BulletinReq req,
        @PathVariable("id") Long id
    ) {
        return service.update(userDetails, req, id);
    }

    /**
     * 切换公告置顶状态
     *
     * @param id ID
     * @return 公告
     */
    @PatchMapping("/{id}/toggle-top")
    @PreAuthorize("hasAuthority('BULLETIN_UPDATE')")
    public Bulletin toggleTop(
        @PathVariable("id") Long id
    ) {
        return service.toggleTop(id);
    }

    /**
     * 发布公告，只能发布"编辑中"的公告
     *
     * @param userDetails 操作用户
     * @param id          ID
     * @return 公告
     */
    @PatchMapping("/{id}/publish")
    @PreAuthorize("hasAuthority('BULLETIN_PUBLISH')")
    public Bulletin publish(
        @AuthenticationPrincipal UserDetailsImpl userDetails,
        @PathVariable("id") Long id
    ) {
        return service.publish(userDetails, id);
    }

    /**
     * 关闭公告，只能关闭"已发布"的公告
     *
     * @param userDetails 操作用户
     * @param id          ID
     * @return 公告
     */
    @PatchMapping("/{id}/close")
    @PreAuthorize("hasAuthority('BULLETIN_CLOSE')")
    public Bulletin close(
        @AuthenticationPrincipal UserDetailsImpl userDetails,
        @PathVariable("id") Long id
    ) {
        return service.close(userDetails, id);
    }

    /**
     * 删除公告，只能删除"编辑中"的公告
     *
     * @param id ID
     * @return 公
     */
    @DeleteMapping("/{id}")
    @PreAuthorize("hasAuthority('BULLETIN_DELETE')")
    public Bulletin delete(
        @PathVariable("id") Long id
    ) {
        return service.delete(id);
    }

}
