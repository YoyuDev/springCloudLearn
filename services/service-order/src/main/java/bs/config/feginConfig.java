package bs.config;

import feign.Logger;
import feign.RetryableException;
import feign.Retryer;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class feginConfig {

    // feign日志级别
    @Bean
    Logger.Level feignLoggerLevel() {
        return Logger.Level.FULL;
    }
    // feign重试
//    @Bean
//    Retryer retryer() {
//        return new Retryer.Default();
//    }

}
