package bs;

import bs.feign.WeatherFeignClient;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

@SpringBootTest
public class WeaterTest {

    @Autowired
    private WeatherFeignClient weatherFeignClient;

// 测试(这里只是做一个演示)
    @Test
    public void test() {
        String weather = weatherFeignClient.getWeather("auth", "token", "cityId");
        System.out.println(weather);
    }
}
