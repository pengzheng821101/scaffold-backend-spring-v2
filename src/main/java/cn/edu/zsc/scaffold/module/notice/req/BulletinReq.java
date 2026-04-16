package cn.edu.zsc.scaffold.module.notice.req;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import javax.validation.constraints.NotBlank;
import java.util.Set;

/**
 * @author pengzheng
 */
@Data
@AllArgsConstructor
@NoArgsConstructor
public class BulletinReq {

    /**
     * 标题
     */
    @NotBlank(message = "接收用户不能为空")
    public String title;

    /**
     * 是否置顶
     */
    public boolean top;

    /**
     * 内容
     */
    @NotBlank(message = "消息内容不能为空")
    public String content;

    /**
     * 备注
     */
    public String remark;

    /**
     * 附件ID集合
     */
    public Set<String> attachmentIds;

}
