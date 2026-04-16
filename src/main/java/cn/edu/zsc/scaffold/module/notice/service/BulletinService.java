package cn.edu.zsc.scaffold.module.notice.service;

import cn.edu.zsc.scaffold.framework.security.UserDetailsImpl;
import cn.edu.zsc.scaffold.module.common.service.BaseService;
import cn.edu.zsc.scaffold.module.notice.domain.Bulletin;
import cn.edu.zsc.scaffold.module.notice.query.BulletinQuery;
import cn.edu.zsc.scaffold.module.notice.repo.BulletinRepo;
import cn.edu.zsc.scaffold.module.notice.req.BulletinReq;
import cn.edu.zsc.scaffold.module.system.service.AttachmentService;
import cn.edu.zsc.scaffold.module.system.service.UserService;
import org.hibernate.Hibernate;
import org.springframework.beans.BeanUtils;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.EnumSet;

/**
 * 系统公告Service
 *
 * @author pengzheng
 */
@Service
public class BulletinService extends BaseService<Bulletin, Long, BulletinRepo> {

    private final UserService userService;
    private final AttachmentService attachmentService;

    public BulletinService(UserService userService, AttachmentService attachmentService, BulletinRepo repo) {
        this.userService = userService;
        this.attachmentService = attachmentService;
        this.repo = repo;
    }

    /**
     * 查询公告详情
     *
     * @param id    ID
     * @param state 公告状态
     * @return 公告详情
     */
    public Bulletin detail(Long id, Bulletin.State state) {
        Bulletin bulletin = getOne(id);
        if (state != null) {
            bulletin.state.checkStatus(state);
        }
        Hibernate.initialize(bulletin.content);
        Hibernate.initialize(bulletin.attachments);
        return bulletin;
    }

    /**
     * 分页查询公告
     *
     * @param query    查询表单
     * @param pageable 分页参数
     * @return 页面数据
     */
    public Page<Bulletin> page(BulletinQuery query, Pageable pageable) {
        return repo.page(query, pageable);
    }

    /**
     * 新建公告
     *
     * @param userDetails 操作用户
     * @param req         表单数据
     * @return 新建的公告
     */
    public Bulletin create(UserDetailsImpl userDetails, BulletinReq req) {
        Bulletin bulletin = new Bulletin();
        BeanUtils.copyProperties(req, bulletin);
        bulletin.state = Bulletin.State.编辑中;
        bulletin.editUser = userService.getOne(userDetails.id);
        bulletin.editTime = LocalDateTime.now();
        bulletin.attachments = attachmentService.findAllById(req.attachmentIds);
        return save(bulletin);
    }

    /**
     * 修改公告，只能修改"编辑中"或"已发布"的公告
     *
     * @param userDetails 操作用户
     * @param req         表单数据
     * @return 已修改的公告
     */
    public Bulletin update(UserDetailsImpl userDetails, BulletinReq req, Long id) {
        Bulletin bulletin = getOne(id);
        bulletin.state.checkStatus(EnumSet.of(Bulletin.State.编辑中, Bulletin.State.已发布));
        BeanUtils.copyProperties(req, bulletin);
        bulletin.editUser = userService.getOne(userDetails.id);
        bulletin.editTime = LocalDateTime.now();
        bulletin.state = Bulletin.State.编辑中;
        bulletin.attachments = attachmentService.findAllById(req.attachmentIds);
        return save(bulletin);
    }

    /**
     * 发布公告，只能发布"编辑中"的公告
     *
     * @param userDetails 操作用户
     * @param id          ID
     * @return 已发布的公告
     */
    public Bulletin publish(UserDetailsImpl userDetails, Long id) {
        Bulletin bulletin = getOne(id);
        bulletin.state.checkStatus(Bulletin.State.编辑中);
        bulletin.state = Bulletin.State.已发布;
        bulletin.publishUser = userService.getOne(userDetails.id);
        bulletin.publishTime = LocalDateTime.now();
        return save(bulletin);
    }

    /**
     * 关闭公告，只能关闭"已发布"的公告
     *
     * @param userDetails 操作用户
     * @param id          ID
     * @return 已关闭的公告
     */
    public Bulletin close(UserDetailsImpl userDetails, Long id) {
        Bulletin bulletin = getOne(id);
        bulletin.top = false;
        bulletin.state.checkStatus(Bulletin.State.已发布);
        bulletin.state = Bulletin.State.已关闭;
        bulletin.closeUser = userService.getOne(userDetails.id);
        bulletin.closeTime = LocalDateTime.now();
        return save(bulletin);
    }

    /**
     * 切换公告置顶状态
     *
     * @param id ID
     * @return 被更新的公告
     */
    public Bulletin toggleTop(Long id) {
        Bulletin bulletin = getOne(id);
        bulletin.top = !bulletin.top;
        return save(bulletin);
    }

    /**
     * 删除公告，只能删除"编辑中"的公告
     *
     * @param id ID
     * @return 已删除的公告
     */
    public Bulletin delete(Long id) {
        Bulletin bulletin = getOne(id);
        bulletin.state.checkStatus(Bulletin.State.编辑中);
        return delete(bulletin);
    }

}
