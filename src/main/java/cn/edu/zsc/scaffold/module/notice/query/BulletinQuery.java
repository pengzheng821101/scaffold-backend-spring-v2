package cn.edu.zsc.scaffold.module.notice.query;

import cn.edu.zsc.scaffold.module.notice.domain.Bulletin;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.format.annotation.DateTimeFormat;

import java.time.LocalDateTime;
import java.util.Set;

/**
 * 系统公告Query
 *
 * @author pengzheng
 */
@Data
@AllArgsConstructor
@NoArgsConstructor
public class BulletinQuery {

    /**
     * 标题，模糊查询
     */
    public String title;

    /**
     * 状态，只用于管理员查询
     */
    public Set<Bulletin.State> states;

    /**
     * 公告发布时间区间起始
     */
    @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME)
    public LocalDateTime publishTimeBegin;

    /**
     * 公告发布时间区间终止
     */
    @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME)
    public LocalDateTime publishTimeEnd;
}
