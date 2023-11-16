package cn.edu.zsc.scaffold.framework.freemarker;

import freemarker.template.Configuration;
import org.springframework.context.annotation.Bean;

@org.springframework.context.annotation.Configuration
public class FreemarkerConfiguration {

    @Bean
    public Configuration freemarkerConfig() {
        Configuration configuration = new Configuration(Configuration.VERSION_2_3_0);
        configuration.setAPIBuiltinEnabled(true);
        configuration.setClassForTemplateLoading(this.getClass(), "/templates/");
        return configuration;
    }

}
