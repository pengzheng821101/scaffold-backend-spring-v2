package cn.edu.zsc.scaffold.module.notice.query;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.Set;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class MessageQuery {
    public Set<Long> messageIds;
}
