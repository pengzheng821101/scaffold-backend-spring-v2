package cn.edu.zsc.scaffold.module.system.domain;

import capital.scalable.restdocs.jackson.RestdocsNotExpanded;
import cn.edu.zsc.scaffold.module.common.domain.BaseEntity;
import cn.edu.zsc.scaffold.module.common.domain.EnableState;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.hibernate.annotations.Fetch;
import org.hibernate.annotations.FetchMode;

import javax.persistence.*;
import java.util.Set;

/**
 * 用户
 *
 * @author pengzheng
 */
@AllArgsConstructor
@NoArgsConstructor
@Setter
@Getter
@JsonIgnoreProperties({"createAt", "updateAt", "openId", "username", "password", "phone", "email", "avatar",
    "enableState", "remark", "identity", "identities"})
@Entity
@Table(indexes = {@Index(columnList = "updateAt"), @Index(columnList = "enableState")})
public class User extends BaseEntity {

    /**
     * 用户的微信openId
     */
    public String openId;

    /**
     * 用户名、员工编号
     */
    @Column(nullable = false, unique = true)
    public String username;

    /**
     * 姓名
     */
    @Column(nullable = false)
    public String name;

    /**
     * 密码
     */
    @Column(nullable = false)
    public String password;

    /**
     * 手机号码
     */
    @Column(nullable = false, unique = true)
    public String phone;

    /**
     * 电子邮件
     */
    @Column(unique = true)
    public String email;

    /**
     * 头像附件ID
     */
    public String avatar;

    /**
     * 启用状态
     */
    @Column(nullable = false)
    @Enumerated(EnumType.STRING)
    public EnableState enableState = EnableState.启用;

    /**
     * 备注说明
     */
    public String remark;

    /**
     * 当前的身份
     */
    @Embedded
    @RestdocsNotExpanded
    public Identity identity;

    /**
     * 拥有的身份
     */
    @RestdocsNotExpanded
    @ElementCollection
    @Fetch(FetchMode.SUBSELECT)
    public Set<Identity> identities;

}

