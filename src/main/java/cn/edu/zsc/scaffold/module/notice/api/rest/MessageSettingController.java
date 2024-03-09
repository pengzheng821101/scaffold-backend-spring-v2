package cn.edu.zsc.scaffold.module.notice.api.rest;

import cn.edu.zsc.scaffold.module.notice.domain.MessageSetting;
import cn.edu.zsc.scaffold.module.notice.domain.MessageType;
import cn.edu.zsc.scaffold.module.notice.dto.MessageSettingDto;
import cn.edu.zsc.scaffold.module.notice.service.MessageSettingService;
import lombok.AllArgsConstructor;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.Collection;

/**
 * 系统消息设置Controller
 *
 * @author pengzheng
 */
@AllArgsConstructor
@RestController
@RequestMapping("api/rest/message-setting")
public class MessageSettingController {

    private final MessageSettingService service;

    /**
     * 获取所有的系统消息设置
     * @return 系统消息设置列表
     */
    @GetMapping("/all")
    @PreAuthorize("hasAuthority('MESSAGE_SETTING_QUERY')")
    public Collection<MessageSetting> all() {
        return service.list();
    }

    /**
     * 更新系统消息设置
     * @param dto 表单数据
     * @param id 系统消息设置ID，类型为：系统消息类型
     * @return 系统消息设置
     */
    @PatchMapping("/{id}")
    @PreAuthorize("hasAuthority('MESSAGE_SETTING_UPDATE')")
    public MessageSetting update(
            @RequestBody MessageSettingDto dto,
            @PathVariable MessageType id
    ) {
        return service.update(dto, id);
    }

    /**
     * 切换系统消息设置状态
     * @param id 系统消息设置ID，类型为：系统消息类型
     * @return 系统消息设置
     */
    @PatchMapping("{id}/toggle")
    @PreAuthorize("hasAuthority('MESSAGE_SETTING_TOGGLE')")
    public MessageSetting toggle(
            @PathVariable MessageType id
    ) {
        return service.toggle(id);
    }

}
