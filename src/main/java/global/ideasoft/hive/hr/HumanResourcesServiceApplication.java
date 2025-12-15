package global.ideasoft.hive.hr;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.EnableAutoConfiguration;
import org.springframework.boot.autoconfigure.SpringBootApplication;


@SpringBootApplication(exclude = {
        org.springframework.boot.autoconfigure.security.servlet.SecurityAutoConfiguration.class,
        org.springframework.boot.autoconfigure.security.servlet.UserDetailsServiceAutoConfiguration.class
})
/**  Temprory disable until security config is added
 *  * @EnableDiscoveryClient */
public class HumanResourcesServiceApplication {

    public static void main(String[] args) {
        SpringApplication.run(HumanResourcesServiceApplication.class, args);
    }

}
