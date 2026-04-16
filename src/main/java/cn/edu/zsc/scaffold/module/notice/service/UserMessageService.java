package cn.edu.zsc.scaffold.module.notice.service;

import cn.edu.zsc.scaffold.framework.message.email.EmailSender;
import cn.edu.zsc.scaffold.framework.message.sms.SmsSender;
import cn.edu.zsc.scaffold.framework.security.UserDetailsImpl;
import cn.edu.zsc.scaffold.module.common.service.BaseService;
import cn.edu.zsc.scaffold.module.notice.domain.Message;
import cn.edu.zsc.scaffold.module.notice.domain.MessagePayload;
import cn.edu.zsc.scaffold.module.notice.domain.MessageSetting;
import cn.edu.zsc.scaffold.module.notice.domain.UserMessage;
import cn.edu.zsc.scaffold.module.notice.query.UserMessageQuery;
import cn.edu.zsc.scaffold.module.notice.repo.MessageRepo;
import cn.edu.zsc.scaffold.module.notice.repo.UserMessageRepo;
import cn.edu.zsc.scaffold.module.notice.req.UserMessageReq;
import cn.edu.zsc.scaffold.module.system.domain.Attachment;
import cn.edu.zsc.scaffold.module.system.domain.User;
import cn.edu.zsc.scaffold.module.system.service.AttachmentService;
import cn.edu.zsc.scaffold.module.system.service.UserService;
import cn.hutool.core.util.ObjectUtil;
import com.samskivert.mustache.Template;
import org.hibernate.Hibernate;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.scheduling.annotation.Async;
import org.springframework.stereotype.Service;
import org.springframework.util.StringUtils;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;


/**
 * 用户消息Service
 *
 * @author pengzheng
 */
@Service
public class UserMessageService extends BaseService<UserMessage, UserMessage.Id, UserMessageRepo> {

    private final MessageRepo messageRepo;
    private final MessageSettingService messageSettingService;
    private final UserService userService;
    private final AttachmentService attachmentService;
    private final EmailSender emailSender;
    private final SmsSender smsSender;

    public UserMessageService(MessageRepo messageRepo, MessageSettingService messageSettingService, UserService userService,
                              AttachmentService attachmentService, EmailSender emailSender, SmsSender smsSender,
                              UserMessageRepo repo) {
        this.messageRepo = messageRepo;
        this.messageSettingService = messageSettingService;
        this.userService = userService;
        this.attachmentService = attachmentService;
        this.emailSender = emailSender;
        this.smsSender = smsSender;
        this.repo = repo;
    }

    /**
     * 查询用户消息详情
     *
     * @param id ID
     * @return 用户消息详情
     */
    public UserMessage detail(UserMessage.Id id) {
        UserMessage userMessage = getOne(id);
        Hibernate.initialize(userMessage.message.content);
        Hibernate.initialize(userMessage.message.attachments);
        return userMessage;
    }

    /**
     * 分页查询用户消息
     *
     * @param query    查询表单
     * @param pageable 分页参数
     * @return 页面数据
     */
    public Page<UserMessage> page(UserMessageQuery query, Pageable pageable) {
        return repo.page(query, pageable);
    }

    /**
     * 管理员手动创建用户消息并发送
     *
     * @param req 表单数据
     * @return 创建的用户消息列表
     */
    public List<UserMessage> createByAdmin(UserMessageReq req) {
        Set<User> users = req.userIds.stream().map(userService::getOne).collect(Collectors.toSet());
        List<Attachment> attachments = attachmentService.findAllById(req.attachmentIds);
        Message message = messageRepo.save(new Message(req.type, false, req.email, req.sms, req.html,
            req.title, req.content, attachments));
        Set<UserMessage> userMessages = users.stream().map(user ->
            new UserMessage(user, message, false, null)).collect(Collectors.toSet());
        send(users, message);
        return repo.saveAll(userMessages);
    }

    /**
     * 系统自动创建用户消息并发送，通常是由事件驱动，发送给单个用户的信息
     *
     * @param receiver 接收者
     * @param payload  消息内容
     * @return 创建的系统消息
     */
    public UserMessage createBySystem(User receiver, MessagePayload payload) {
        MessageSetting messageSetting = messageSettingService.getOne(payload.type);
        Template compiledTemplate = messageSettingService.getCompiledTemplate(payload.type);
        if(compiledTemplate != null && !messageSetting.disabled) {
            String content = compiledTemplate.execute(payload);
            Message message = messageRepo.save(new Message(payload.type, true, messageSetting.email, messageSetting.sms,
                messageSetting.html, payload.type.name(), content, null));
            UserMessage userMessage = repo.save(new UserMessage(receiver, message, false, null));
            send(receiver, message);
            return userMessage;
        }
        return null;
    }

    /**
     * 统计用户未读消息数量
     *
     * @param userDetails 操作用户
     * @return 未读消息数量
     */
    public int countUnread(UserDetailsImpl userDetails) {
        return repo.countByUserIdAndRead(userDetails.id, false);
    }

    /**
     * 设为已读
     *
     * @param userDetails 操作用户
     * @param messageIds  消息ID集合，如为空，则将该用户的所有未读消息设为已读
     * @return 修改记录数量
     */
    public int markAsRead(UserDetailsImpl userDetails, Set<Long> messageIds) {
        if (ObjectUtil.isEmpty(messageIds)) {
            return repo.markAsRead(userDetails.id, LocalDateTime.now());
        }
        return repo.markAsRead(userDetails.id, messageIds, LocalDateTime.now());
    }

    /**
     * 以邮件、短信等形式发送消息，只有非html格式的消息才能以短信方式发送
     *
     * @param users   接收者
     * @param message 消息
     */
    @Async
    void send(Set<User> users, Message message) {
        if (message.email) {
            emailSender.send(users.stream().map(User::getEmail).collect(Collectors.toSet()), message);
        }
        if (message.sms && !message.html) {
            smsSender.send(users.stream().map(User::getPhone).collect(Collectors.toSet()), message.content);
        }
    }

    /**
     * 以邮件、短信等形式发送消息，只有非html格式的消息才能以短信方式发送
     *
     * @param user    接收者
     * @param message 消息
     */
    @Async
    void send(User user, Message message) {
        if (message.email && StringUtils.hasText(user.email)) {
            emailSender.send(user.email, message);
        }
        if (message.sms && !message.html && StringUtils.hasText(user.phone)) {
            smsSender.send(user.phone, message.content);
        }
    }

}
