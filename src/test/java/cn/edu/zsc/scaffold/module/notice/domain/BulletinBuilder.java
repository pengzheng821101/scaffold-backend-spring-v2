package cn.edu.zsc.scaffold.module.notice.domain;

import cn.edu.zsc.scaffold.module.common.domain.BaseEntityBuilder;
import cn.edu.zsc.scaffold.module.system.domain.Attachment;
import cn.edu.zsc.scaffold.module.system.domain.User;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

import static org.apache.commons.lang3.RandomStringUtils.randomAlphabetic;

/**
 * @author pengzheng
 */
public final class BulletinBuilder extends BaseEntityBuilder {
    public String title;
    public Bulletin.State state = Bulletin.State.编辑中;
    public boolean top;
    public User editUser;
    public LocalDateTime editTime;
    public User publishUser;
    public LocalDateTime publishTime;
    public User closeUser;
    public LocalDateTime closeTime;
    public String content;
    public String remark;
    public List<Attachment> attachments;

    private BulletinBuilder() {
        this.title = randomAlphabetic(5);
        this.editTime = LocalDateTime.now().minusDays(2);
        this.publishTime = LocalDateTime.now().minusDays(1);
        this.content = randomAlphabetic(20);
        this.attachments = new ArrayList<>();
    }

    public static BulletinBuilder aBulletin() {
        return new BulletinBuilder();
    }

    public BulletinBuilder title(String title) {
        this.title = title;
        return this;
    }

    public BulletinBuilder state(Bulletin.State state) {
        this.state = state;
        return this;
    }

    public BulletinBuilder top(boolean top) {
        this.top = top;
        return this;
    }

    public BulletinBuilder editUser(User editUser) {
        this.editUser = editUser;
        return this;
    }

    public BulletinBuilder editTime(LocalDateTime editTime) {
        this.editTime = editTime;
        return this;
    }

    public BulletinBuilder publishUser(User publishUser) {
        this.publishUser = publishUser;
        return this;
    }

    public BulletinBuilder publishTime(LocalDateTime publishTime) {
        this.publishTime = publishTime;
        return this;
    }

    public BulletinBuilder closeUser(User closeUser) {
        this.closeUser = closeUser;
        return this;
    }

    public BulletinBuilder closeTime(LocalDateTime closeTime) {
        this.closeTime = closeTime;
        return this;
    }

    public BulletinBuilder content(String content) {
        this.content = content;
        return this;
    }

    public BulletinBuilder remark(String remark) {
        this.remark = remark;
        return this;
    }

    public BulletinBuilder attachments(List<Attachment> attachments) {
        this.attachments = attachments;
        return this;
    }

    public Bulletin build() {
        Bulletin bulletin = new Bulletin();
        bulletin.setCreateAt(createAt);
        bulletin.setUpdateAt(updateAt);
        bulletin.setTitle(title);
        bulletin.setState(state);
        bulletin.setTop(top);
        bulletin.setEditUser(editUser);
        bulletin.setEditTime(editTime);
        bulletin.setPublishUser(publishUser);
        bulletin.setPublishTime(publishTime);
        bulletin.setCloseUser(closeUser);
        bulletin.setCloseTime(closeTime);
        bulletin.setContent(content);
        bulletin.setRemark(remark);
        bulletin.setAttachments(attachments);
        return bulletin;
    }
}
