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

    @GetMapping("/all")
    @PreAuthorize("hasAuthority('MESSAGE_SETTING_QUERY')")
    public Collection<MessageSetting> all() {
        return service.list();
    }

    @PatchMapping("/{id}")
    @PreAuthorize("hasAuthority('MESSAGE_SETTING_UPDATE')")
    public MessageSetting update(
            @RequestBody MessageSettingDto dto,
            @PathVariable MessageType id
    ) {
        return service.update(dto, id);
    }

    @PatchMapping("{id}/toggle")
    @PreAuthorize("hasAuthority('MESSAGE_SETTING_TOGGLE')")
    public MessageSetting toggle(
            @PathVariable MessageType id
    ) {
        return service.toggle(id);
    }

}
