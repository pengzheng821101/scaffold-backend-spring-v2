package cn.edu.zsc.scaffold.module.notice.service;

import cn.edu.zsc.scaffold.module.common.service.CacheEnumService;
import cn.edu.zsc.scaffold.module.notice.domain.MessageSetting;
import cn.edu.zsc.scaffold.module.notice.domain.MessageType;
import cn.edu.zsc.scaffold.module.notice.repo.MessageSettingRepo;
import cn.edu.zsc.scaffold.module.notice.req.MessageSettingReq;
import com.samskivert.mustache.Mustache;
import com.samskivert.mustache.Template;
import org.springframework.beans.BeanUtils;
import org.springframework.stereotype.Service;
import org.springframework.util.StringUtils;

import java.util.HashMap;
import java.util.Map;

/**
 * 系统默认消息设置Service
 *
 * @author pengzheng
 */
@Service
public class MessageSettingService extends CacheEnumService<MessageSetting, MessageType, MessageSettingRepo> {

    private final Map<MessageType, Template> compiledTemplateMap = new HashMap<>();

    private final Mustache.Compiler compiler;

    public MessageSettingService(MessageSettingRepo repo) {
        this.repo = repo;
        this.compiler = Mustache.compiler();
    }

    @Override
    protected void cache(MessageSetting entity) {
        super.cache(entity);
        if (StringUtils.hasText(entity.template)) {
            compiledTemplateMap.put(entity.id, compiler.compile(entity.template));
        }
    }

    @Override
    public void clearCache() {
        super.clearCache();
        compiledTemplateMap.clear();
    }

    /**
     * 根据消息类型，返回缓存的Mustache编译模板
     *
     * @param messageType 消息类型
     * @return Mustache编译模板
     */
    public Template getCompiledTemplate(MessageType messageType) {
        return compiledTemplateMap.get(messageType);
    }

    /**
     * 更新系统默认消息设置
     *
     * @param req 表单数据
     * @param id  系统消息类型
     * @return 系统消息设置
     */
    public MessageSetting update(MessageSettingReq req, MessageType id) {
        MessageSetting setting = getOne(id);
        BeanUtils.copyProperties(req, setting);
        return save(setting);
    }

    /**
     * 切换系统默认消息设置
     *
     * @param id 系统消息模板id
     * @return 被更新的消息模板
     */
    public MessageSetting toggle(MessageType id) {
        MessageSetting messageSetting = getOne(id);
        messageSetting.disabled = !messageSetting.disabled;
        return save(messageSetting);
    }

}
