package cn.edu.zsc.scaffold.framework.json;

import com.fasterxml.jackson.databind.Module;
import com.fasterxml.jackson.datatype.hibernate5.Hibernate5Module;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

/**
 * @author pengzheng
 */
@Configuration
public class Hibernate5ModuleConfiguration {
    @Bean
    protected Module module() {
        return new Hibernate5Module();
    }
}
