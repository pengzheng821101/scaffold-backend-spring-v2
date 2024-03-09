package cn.edu.zsc.scaffold.module.notice.domain;

import capital.scalable.restdocs.jackson.RestdocsNotExpanded;
import cn.edu.zsc.scaffold.module.common.domain.IState;
import cn.edu.zsc.scaffold.module.system.domain.User;
import cn.edu.zsc.scaffold.module.common.domain.BaseEntity;
import cn.edu.zsc.scaffold.module.system.domain.Attachment;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.hibernate.annotations.Fetch;
import org.hibernate.annotations.FetchMode;

import javax.persistence.*;
import java.time.LocalDateTime;
import java.util.List;

/**
 * 系统公告Domain
 *
 * @author pengzheng
 */
@Setter
@Getter
@NoArgsConstructor
@AllArgsConstructor
@Entity
public class Bulletin extends BaseEntity {

    /**
     * 标题
     */
    @Column(nullable = false)
    public String title;

    /**
     * 状态
     */
    @Enumerated(EnumType.STRING)
    public State state = State.编辑中;

    /**
     * 是否置顶
     */
    @Column(nullable = false)
    public boolean top;

    /**
     * 编辑者
     */
    @RestdocsNotExpanded
    @OneToOne(fetch = FetchType.EAGER)
    public User editUser;

    /**
     * 编辑时间
     */
    public LocalDateTime editTime;

    /**
     * 审核发布者
     */
    @RestdocsNotExpanded
    @OneToOne(fetch = FetchType.EAGER)
    public User publishUser;

    /**
     * 审核发布时间
     */
    public LocalDateTime publishTime;

    /**
     * 关闭者
     */
    @RestdocsNotExpanded
    @OneToOne(fetch = FetchType.EAGER)
    public User closeUser;

    /**
     * 关闭时间
     */
    public LocalDateTime closeTime;

    /**
     * 内容
     */
    @Lob
    @Basic(fetch = FetchType.LAZY)
    public String content;

    /**
     * 备注说明
     */
    public String remark;

    /**
     * 附件列表
     */
    @RestdocsNotExpanded
    @ManyToMany
    @Fetch(FetchMode.SUBSELECT)
    @OrderBy("uploadAt ASC")
    public List<Attachment> attachments;

    public enum State implements IState<State> {
        编辑中,
        已发布,
        已关闭
    }
}
