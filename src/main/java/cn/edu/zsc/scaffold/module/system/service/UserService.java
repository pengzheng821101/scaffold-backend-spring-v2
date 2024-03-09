package cn.edu.zsc.scaffold.module.system.service;

import cn.edu.zsc.scaffold.exception.ConstraintException;
import cn.edu.zsc.scaffold.module.common.domain.EnableState;
import cn.edu.zsc.scaffold.module.common.service.CacheBaseService;
import cn.edu.zsc.scaffold.module.notice.domain.MessagePayload;
import cn.edu.zsc.scaffold.module.notice.service.UserMessageService;
import cn.edu.zsc.scaffold.module.system.domain.Dept;
import cn.edu.zsc.scaffold.module.system.domain.Identity;
import cn.edu.zsc.scaffold.module.system.domain.Role;
import cn.edu.zsc.scaffold.module.system.domain.User;
import cn.edu.zsc.scaffold.module.system.dto.IdentityDto;
import cn.edu.zsc.scaffold.module.system.dto.UserCreateDto;
import cn.edu.zsc.scaffold.module.system.dto.UserUpdateDto;
import cn.edu.zsc.scaffold.module.system.dto.UserUpdatePasswordDto;
import cn.edu.zsc.scaffold.module.system.query.UserQuery;
import cn.edu.zsc.scaffold.module.system.repo.UserRepo;
import cn.hutool.core.date.DateUtil;
import org.apache.commons.lang3.StringUtils;
import org.hibernate.Hibernate;
import org.springframework.beans.BeanUtils;
import org.springframework.context.annotation.Lazy;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.List;
import java.util.Objects;
import java.util.stream.Collectors;

/**
 * 用户Service
 *
 * @author pengzheng
 */
@Service
public class UserService extends CacheBaseService<User, UserRepo> {

    private final PasswordEncoder passwordEncoder;
    private final DeptService deptService;
    private final RoleService roleService;
    private final UserMessageService messageService;

    public UserService(UserRepo repo, PasswordEncoder passwordEncoder, DeptService deptService,
                       RoleService roleService, @Lazy UserMessageService messageService) {
        this.repo = repo;
        this.passwordEncoder = passwordEncoder;
        this.deptService = deptService;
        this.roleService = roleService;
        this.messageService = messageService;
    }

    /**
     * 根据身份表单数据，构建身份对象
     *
     * @param dto 表单数据
     * @return Identity 身份对象
     */
    public Identity identityFrom(IdentityDto dto) {
        Role role = roleService.getOne(dto.roleId);
        Dept dept = deptService.getOne(dto.deptId);
        if(role.enableState == EnableState.停用) {
            throw new ConstraintException("角色ID", dto.roleId, "该角色已停用");
        }
        if(dept.enableState == EnableState.停用) {
            throw new ConstraintException("部门ID", dto.deptId, "该部门已停用");
        }
        return role.deptType.equals(dept.type) ? new Identity(dept, role) : null;
    }

    public void updateIdentity(Identity identity, Long id) {
        User user = map.get(id);
        repo.updateIdentity(identity, id);
        user.identity = identity;
    }

    public boolean existUsername(String userName) {
        return repo.existsByUsername(userName);
    }

    public boolean existPhone(String phone) {
        return repo.existsByPhone(phone);
    }

    public boolean existEmail(String email) {
        return repo.existsByEmail(email);
    }

    /**
     * 分页查询用户
     *
     * @param query    查询表单
     * @param pageable 分页参数
     * @return Page<User> 用户分页数据
     */
    public Page<User> page(UserQuery query, Pageable pageable) {
        Page<User> page = repo.page(query, pageable);
        List<User> list = page.getContent();
        list.forEach(user -> Hibernate.initialize(user.identities));
        return page;
    }

    /**
     * 创建用户
     *
     * @param dto 表单数据
     * @return User 被创建的用户
     */
    public User create(UserCreateDto dto) {
        if (repo.existsByUsername(dto.username)) {
            throw new ConstraintException("用户名", dto.username, "用户名已存在");
        }
        if (repo.existsByPhone(dto.phone)) {
            throw new ConstraintException("手机号码", dto.phone, "手机号码已存在");
        }
        if (repo.existsByEmail(dto.email)) {
            throw new ConstraintException("邮箱地址", dto.email, "邮箱地址已存在");
        }
        User user = newObject();
        BeanUtils.copyProperties(dto, user, "password", "identities");
        user.password = passwordEncoder.encode(dto.password);
        user.identities = dto.identities.stream().map(this::identityFrom).filter(Objects::nonNull).collect(Collectors.toSet());
        user.identity = user.identities.stream().findFirst().orElse(null);
        return save(user);
    }

    /**
     * 更新用户信息
     *
     * @param dto 表单数据
     * @param id  更新用户ID
     * @return User 更新后的用户
     */
    public User update(UserUpdateDto dto, Long id) {
        User user = getOne(id);
        if (!user.username.equals(dto.username) && repo.existsByUsername(dto.username)) {
            throw new ConstraintException("用户名", dto.phone, "用户名已存在");
        }
        if (!user.phone.equals(dto.phone) && repo.existsByPhone(dto.phone)) {
            throw new ConstraintException("手机号", dto.phone, "手机号已存在");
        }
        if (!user.email.equals(dto.email) && repo.existsByEmail(dto.email)) {
            throw new ConstraintException("邮箱地址", dto.email, "邮箱地址已存在");
        }
        BeanUtils.copyProperties(dto, user, "identities");
        user.identities = dto.identities.stream().map(this::identityFrom).filter(Objects::nonNull).collect(Collectors.toSet());
        user.identity = user.identities.stream().filter(identity ->
            identity.equals(user.identity)).findFirst().orElse(null);
        return save(user);
    }

    /**
     * 更新用户密码
     *
     * @param dto 新密码表单数据
     * @param id  更新用户ID
     */
    public void updatePassword(UserUpdatePasswordDto dto, Long id) {
        if (!dto.password.equals(dto.passwordRepeat)) {
            throw new ConstraintException("新密码与确认密码不一致");
        }
        User user = getOne(id);
        user.setPassword(passwordEncoder.encode(dto.password));
        save(user);
        MessagePayload.ResetPassword payload = new MessagePayload.ResetPassword(user.name, DateUtil.now());
        messageService.createBySystem(user, payload);
    }

    /**
     * 切换用户状态
     *
     * @param id 用户id
     * @return 被更新的用户
     */
    public User toggle(Long id) {
        User user = getOne(id);
        user.enableState = user.enableState == EnableState.停用 ? EnableState.启用 : EnableState.停用;
        return save(user);
    }

}
