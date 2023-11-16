package cn.edu.zsc.scaffold.module.system.domain;

import cn.edu.zsc.scaffold.module.common.domain.BaseEntityBuilder;
import cn.edu.zsc.scaffold.module.common.domain.EnableState;

import java.util.Set;

import static org.apache.commons.lang3.RandomStringUtils.randomAlphabetic;
import static org.apache.commons.lang3.RandomStringUtils.randomAlphanumeric;

/**
 * @author pengzheng
 */
public final class UserBuilder extends BaseEntityBuilder {
    public String username;
    public String name;
    public String password;
    public String phone;
    public String email;
    public String avatar;
    public EnableState enableState = EnableState.启用;
    public String remark;
    public Identity identity;
    public Set<Identity> identities;

    private UserBuilder(Identity identity, Set<Identity> identities) {
        this.username = randomAlphabetic(5);
        this.name = randomAlphabetic(5);
        this.password = randomAlphabetic(5);
        this.phone = "139" + randomAlphanumeric(8);
        this.email = randomAlphanumeric(8) + "@" + randomAlphanumeric(6) + ".com";
        this.avatar = randomAlphabetic(40);
        this.remark = randomAlphabetic(5);
        this.identity = identity;
        this.identities = identities;
    }

    public static UserBuilder anUser(Identity identity, Set<Identity> identities) {
        return new UserBuilder(identity, identities);
    }

    public UserBuilder username(String username) {
        this.username = username;
        return this;
    }

    public UserBuilder name(String name) {
        this.name = name;
        return this;
    }

    public UserBuilder password(String password) {
        this.password = password;
        return this;
    }

    public UserBuilder phone(String phone) {
        this.phone = phone;
        return this;
    }

    public UserBuilder email(String email) {
        this.email = email;
        return this;
    }

    public UserBuilder avatar(String avatar) {
        this.avatar = avatar;
        return this;
    }

    public UserBuilder enableState(EnableState enableState) {
        this.enableState = enableState;
        return this;
    }

    public UserBuilder identity(Identity identity) {
        this.identity = identity;
        return this;
    }

    public UserBuilder identities(Set<Identity> identities) {
        this.identities = identities;
        return this;
    }

    public User build() {
        User user = new User();
        user.setId(id);
        user.setRemark(remark);
        user.setCreateAt(createAt);
        user.setUpdateAt(updateAt);
        user.setUsername(username);
        user.setName(name);
        user.setPassword(password);
        user.setPhone(phone);
        user.setEmail(email);
        user.setAvatar(avatar);
        user.setEnableState(enableState);
        user.setIdentity(identity);
        user.setIdentities(identities);
        return user;
    }
}
