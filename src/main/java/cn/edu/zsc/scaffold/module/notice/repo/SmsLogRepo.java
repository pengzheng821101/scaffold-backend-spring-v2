package cn.edu.zsc.scaffold.module.notice.repo;

import cn.edu.zsc.scaffold.module.common.repo.BaseRepo;
import cn.edu.zsc.scaffold.module.notice.domain.MessageType;
import cn.edu.zsc.scaffold.module.notice.domain.SmsLog;

import java.time.LocalDateTime;

/**
 * 短信记录
 *
 * @author pengzheng
 */

public interface SmsLogRepo extends BaseRepo<SmsLog, Long> {

    long countByPhoneAndTypeAndSendTimeBetween(String phone, MessageType type, LocalDateTime begin, LocalDateTime end);

}

