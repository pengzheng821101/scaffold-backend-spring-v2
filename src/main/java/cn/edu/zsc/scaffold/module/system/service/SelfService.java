package cn.edu.zsc.scaffold.module.system.service;

import cn.edu.zsc.scaffold.exception.ConstraintException;
import cn.edu.zsc.scaffold.exception.UserHasNoIdentityException;
import cn.edu.zsc.scaffold.framework.security.UserDetailsImpl;
import cn.edu.zsc.scaffold.module.system.domain.Identity;
import cn.edu.zsc.scaffold.module.system.domain.User;
import cn.edu.zsc.scaffold.module.system.dto.IdentityDto;
import cn.edu.zsc.scaffold.module.system.dto.SelfUpdateDto;
import cn.edu.zsc.scaffold.module.system.dto.SelfUpdatePasswordDto;
import cn.edu.zsc.scaffold.module.system.repo.UserRepo;
import lombok.AllArgsConstructor;
import org.hibernate.Hibernate;
import org.springframework.beans.BeanUtils;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.Set;
import java.util.stream.Collectors;

/**
 * 用户Service
 *
 * @author pengzheng
 */
@AllArgsConstructor
@Service
public class SelfService {

    private final UserService userService;
    private final UserRepo userRepo;
    private final PasswordEncoder passwordEncoder;

    /**
     * 获取用户自己的信息 TODO: 可能还要加上其它信息
     *
     * @param userDetails 操作用户
     * @return User 用户自己的信息
     */
    public User detail(UserDetailsImpl userDetails) {
        return userService.getOne(userDetails.id);
    }

    /**
     * 用户自己修改信息
     *
     * @param userDetails 操作用户
     * @param dto         表单数据
     * @return User 更新后的用户
     */
    public User update(UserDetailsImpl userDetails, SelfUpdateDto dto) {
        User user = userService.getOne(userDetails.id);
        if (!user.phone.equals(dto.phone) && userService.existPhone(dto.phone)) {
            throw new ConstraintException("手机号码", dto.phone, "手机号码已存在");
        }
        if (!user.email.equals(dto.email) && userService.existEmail(dto.email)) {
            throw new ConstraintException("邮箱地址", dto.email, "邮箱地址已存在");
        }
        BeanUtils.copyProperties(dto, user);
        return userService.save(user);
    }

    /**
     * 用户修改自己的密码
     *
     * @param userDetails 操作用户
     * @param dto         表单数据
     */
    public void updatePassword(UserDetailsImpl userDetails, SelfUpdatePasswordDto dto) {
        User user = userService.getOne(userDetails.id);
        if (!passwordEncoder.matches(dto.oldPassword, user.password)) {
            throw new ConstraintException("旧密码不对");
        }
        if (!dto.password.equals(dto.passwordRepeat)) {
            throw new ConstraintException("新密码与确认密码不一致");
        }
        user.setPassword(passwordEncoder.encode(dto.password));
        userService.save(user);
    }

    /**
     * 用户切换自己的身份
     *
     * @param userDetails 操作用户
     * @param dto         表单数据
     */
    public void switchIdentity(UserDetailsImpl userDetails, IdentityDto dto) {
        Set<Identity> identities = userDetails.getIdentities();
        Identity identity = userService.identityFrom(dto);
        boolean userHasNoIdentity = true;
        if (identity != null) {
            for (Identity element : identities) {
                if (element.equals(identity)) {
                    userDetails.setIdentity(element);
                    userHasNoIdentity = false;
                    break;
                }
            }
        }
        if (userHasNoIdentity) {
            throw new UserHasNoIdentityException("用户没有这个身份，无法切换！");
        }
        if (!identity.enabled()) {
            throw new UserHasNoIdentityException("身份对应的部门或角色已停用，无法切换！");
        }
        // 得到当前的认证信息
        Authentication auth = SecurityContextHolder.getContext().getAuthentication();
        // 生成新的认证信息
        Authentication newAuth = new UsernamePasswordAuthenticationToken(auth.getPrincipal(), auth.getCredentials(),
                identity.getRole().getAuthorities());
        // 重置认证信息
        SecurityContextHolder.getContext().setAuthentication(newAuth);
        userService.updateIdentity(identity, userDetails.getId());
    }

}
