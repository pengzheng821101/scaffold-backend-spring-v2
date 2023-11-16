package cn.edu.zsc.scaffold.framework.message.email;

import lombok.Data;
import org.springframework.boot.context.properties.ConfigurationProperties;

/**
 * @author pengzheng
 */
@Data
@ConfigurationProperties("spring.mail")
public class EmailProperties {
    public String username;
}
