package cn.edu.zsc.scaffold.module.notice.domain;

import cn.edu.zsc.scaffold.module.system.domain.User;
import com.google.common.base.Objects;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import javax.persistence.*;
import java.io.Serializable;
import java.time.LocalDateTime;

/**
 * 用户消息
 *
 * @author pengzheng
 */
@Setter
@Getter
@NoArgsConstructor
@Entity
public class UserMessage implements Serializable {

    /**
     * 用户
     */
    @MapsId("userId")
    @ManyToOne
    public User user;

    /**
     * 消息
     */
    @MapsId("messageId")
    @ManyToOne
    public Message message;

    /**
     * 是否已读
     */
    public boolean read;

    /**
     * 阅读时间
     */
    public LocalDateTime readTime;

    /**
     * 联合主键
     */
    @EmbeddedId
    public Id id;

    public UserMessage(User user, Message message, boolean read, LocalDateTime readTime) {
        this.user = user;
        this.message = message;
        this.read = read;
        this.readTime = readTime;
        this.id = new Id(user.id, message.id);
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        UserMessage that = (UserMessage) o;
        return Objects.equal(id, that.id);
    }

    @Override
    public int hashCode() {
        return Objects.hashCode(id);
    }

    @Setter
    @Getter
    @NoArgsConstructor
    @AllArgsConstructor
    @Embeddable
    public static class Id implements Serializable {

        /**
         * 用户ID
         */
        public Long userId;

        /**
         * 消息ID
         */
        public Long messageId;

        @Override
        public boolean equals(Object o) {
            if (this == o) return true;
            if (o == null || getClass() != o.getClass()) return false;
            Id that = (Id) o;
            return Objects.equal(userId, that.userId) &&
                Objects.equal(messageId, that.messageId);
        }

        @Override
        public int hashCode() {
            return Objects.hashCode(userId, messageId);
        }
    }
}
