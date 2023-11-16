package cn.edu.zsc.scaffold;

import org.junit.jupiter.api.Test;
import org.springframework.boot.context.properties.ConfigurationPropertiesScan;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.web.servlet.ServletComponentScan;
import org.springframework.test.context.ActiveProfiles;

@ActiveProfiles("test")
@ServletComponentScan
@ConfigurationPropertiesScan
@SpringBootTest
class ScaffoldApplicationTests {

    @Test
    void contextLoads() {
    }

}
