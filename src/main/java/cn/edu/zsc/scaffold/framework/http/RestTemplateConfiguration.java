package cn.edu.zsc.scaffold.framework.http;

import org.springframework.boot.web.client.RestTemplateBuilder;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.client.RestTemplate;

/**
 * @author pengzheng
 */
@Configuration
public class RestTemplateConfiguration {
    @Bean
    public RestTemplate restTemplate(RestTemplateBuilder builder) {
        return builder.defaultHeader("Accept", "application/json;charset=utf-8")
            .defaultHeader("Content-Type", "application/x-www-form-urlencoded;charset=utf-8").build();
    }
}
