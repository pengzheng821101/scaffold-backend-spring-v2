package cn.edu.zsc.scaffold.module.notice.api.rest;

import cn.edu.zsc.scaffold.framework.security.UserDetailsImpl;
import cn.edu.zsc.scaffold.module.notice.domain.UserMessage;
import cn.edu.zsc.scaffold.module.notice.query.MessageQuery;
import cn.edu.zsc.scaffold.module.notice.query.UserMessageQuery;
import cn.edu.zsc.scaffold.module.notice.req.UserMessageReq;
import cn.edu.zsc.scaffold.module.notice.service.UserMessageService;
import lombok.AllArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.data.web.PageableDefault;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * 用户消息Controller
 *
 * @author pengzheng
 */
@AllArgsConstructor
@RestController
@RequestMapping("api/rest/message")
public class UserMessageController {

    private final UserMessageService service;

    /**
     * 普通用户查看消息详情
     *
     * @param userDetails 操作用户
     * @param messageId   消息ID
     * @return 用户消息详情
     */
    @GetMapping("/self/{message-id}")
    public UserMessage selfDetail(
            @AuthenticationPrincipal UserDetailsImpl userDetails,
            @PathVariable("message-id") Long messageId
    ) {
        UserMessage.Id id = new UserMessage.Id(userDetails.id, messageId);
        return service.detail(id);
    }

    /**
     * 普通用户分页查询消息，不能设置查询参数userId和username
     *
     * @param userDetails 操作用户
     * @param query       查询参数
     * @param pageable    分页参数
     * @return 分页数据
     */
    @GetMapping("/self")
    public Page<UserMessage> selfPage(
            @AuthenticationPrincipal UserDetailsImpl userDetails,
            UserMessageQuery query,
            @PageableDefault(
                    sort = {"read", "message.createAt"},
                    direction = Sort.Direction.DESC
            ) Pageable pageable
    ) {
        query.userId = userDetails.id;
        query.name = null;
        return service.page(query, pageable);
    }

    /**
     * 普通用户统计自己未读消息数量
     *
     * @param userDetails 操作用户
     * @return 数据
     */
    @GetMapping("/count-unread")
    public int countUnread(
            @AuthenticationPrincipal UserDetailsImpl userDetails) {
        return service.countUnread(userDetails);
    }

    /**
     * 普通用户确认消息已读，如果提交的已读消息ID集合为空，则将所有未读消息设为已读
     *
     * @param userDetails  操作用户
     * @param messageQuery 已读消息ID集合
     * @return 确认已读数量
     */
    @PatchMapping("/acknowledge")
    public int acknowledge(
            @AuthenticationPrincipal UserDetailsImpl userDetails,
            @RequestBody MessageQuery messageQuery
//        @RequestBody Set<Long> messageIds
    ) {
        return service.markAsRead(userDetails, messageQuery.getMessageIds());
    }

    /**
     * 管理查询消息详情
     *
     * @param userId    用户ID
     * @param messageId 消息ID
     * @return 用户消息详情
     */
    @GetMapping("/{user-id}/{message-id}")
    @PreAuthorize("hasAuthority('MESSAGE_QUERY')")
    public UserMessage detail(
            @PathVariable("user-id") Long userId,
            @PathVariable("message-id") Long messageId
    ) {
        UserMessage.Id id = new UserMessage.Id(userId, messageId);
        return service.detail(id);
    }

    /**
     * 管理员分页查询消息
     *
     * @param query    查询参数
     * @param pageable 分页参数
     * @return 分页数据
     */
    @GetMapping
    @PreAuthorize("hasAuthority('MESSAGE_QUERY')")
    public Page<UserMessage> page(
            UserMessageQuery query,
            @PageableDefault(
                    sort = {"message.createAt"},
                    direction = Sort.Direction.DESC
            ) Pageable pageable
    ) {
        return service.page(query, pageable);
    }

    /**
     * 管理员手动创建消息
     *
     * @param req 表单数据
     * @return 消息列表
     */
    @PostMapping
    @PreAuthorize("hasAuthority('MESSAGE_CREATE')")
    public List<UserMessage> create(
            @RequestBody UserMessageReq req
    ) {
        return service.createByAdmin(req);
    }

}
