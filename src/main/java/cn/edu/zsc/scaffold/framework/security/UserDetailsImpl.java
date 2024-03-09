package cn.edu.zsc.scaffold.framework.security;

import cn.edu.zsc.scaffold.exception.UserHasNoIdentityException;
import cn.edu.zsc.scaffold.module.common.domain.EnableState;
import cn.edu.zsc.scaffold.module.system.domain.Authority;
import cn.edu.zsc.scaffold.module.system.domain.Identity;
import cn.edu.zsc.scaffold.module.system.domain.User;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import lombok.*;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;

import java.util.Collection;
import java.util.Set;
import java.util.stream.Collectors;

/**
 * @author pengzheng
 */
@Setter
@Getter
@NoArgsConstructor
@AllArgsConstructor
@Builder
@JsonIgnoreProperties("password")
public class UserDetailsImpl implements UserDetails {

    public Long id;
    public String username;
    public String name;
    public String password;
    public Boolean enabled;
    public Identity identity;
    public Set<Identity> identities;
    public Set<Authority> authorities;
    public String avatar;

    public static UserDetailsImpl from(User user) {
        Set<Identity> identities = user.getIdentities().stream().filter(Identity::enabled)
            .collect(Collectors.toSet());
        Identity identity = (user.identity != null && user.identity.enabled()) ?
            user.identity : identities.stream().findAny().orElseThrow(UserHasNoIdentityException::new);
        return new UserDetailsImpl(
            user.id,
            user.username,
            user.name,
            user.password,
            user.enableState.equals(EnableState.启用),
            identity,
            identities,
            identity.role.authorities,
            user.avatar
        );
    }

    public void setIdentity(Identity identity) {
        this.identity = identity;
        this.authorities = identity.role.authorities;
    }

    @Override
    public Collection<? extends GrantedAuthority> getAuthorities() {
        return authorities;
    }

    @Override
    public boolean isAccountNonExpired() {
        return true;
    }

    @Override
    public boolean isAccountNonLocked() {
        return true;
    }

    @Override
    public boolean isCredentialsNonExpired() {
        return true;
    }

    @Override
    public boolean isEnabled() {
        return enabled;
    }

}
