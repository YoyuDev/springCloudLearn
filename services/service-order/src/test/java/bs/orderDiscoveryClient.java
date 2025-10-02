package bs;

import com.alibaba.cloud.nacos.discovery.NacosServiceDiscovery;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.cloud.client.ServiceInstance;
import org.springframework.cloud.client.discovery.DiscoveryClient;

import java.util.List;

@SpringBootTest
public class orderDiscoveryClient {
    /*
    * 输出服务列表信息Test
     */
//  利用springcloud输出
    @Autowired
    DiscoveryClient discoveryClient;
    @Test
    void discoveryTest(){
        for (String service : discoveryClient.getServices()) {

            System.out.println("services=" + service);
            //获取ip+ port
            List<ServiceInstance> instances = discoveryClient.getInstances(service);
            for (ServiceInstance instance : instances) {
                System.out.println("ip:" + instance.getHost() + "  port=" + instance.getPort());
            }
        }
    }
//  利用nacos输出
    @Autowired
    NacosServiceDiscovery  nacosServiceDiscovery;

    @Test
    void nacosDiscoveryTest() throws Exception {
        for (String service : nacosServiceDiscovery.getServices()) {
            System.out.println("nacos service=" + service);
            List<ServiceInstance> instances = nacosServiceDiscovery.getInstances(service);
            for (ServiceInstance instance : instances) {
                System.out.println("ip:" + instance.getHost() + "  port=" + instance.getPort());
            }
        }
    }
}
