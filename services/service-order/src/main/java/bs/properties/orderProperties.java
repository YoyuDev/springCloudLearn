package bs.properties;


import lombok.Data;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.stereotype.Component;

@Component
@ConfigurationProperties(prefix = "order")    // 批量 绑定在nacos下，配置文件前缀为order
@Data
public class orderProperties {
    String timeout;
    String autoConfirm;
}
