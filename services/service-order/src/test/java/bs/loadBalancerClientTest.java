package bs;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.cloud.client.ServiceInstance;
import org.springframework.cloud.client.discovery.DiscoveryClient;
import org.springframework.cloud.client.loadbalancer.LoadBalancerClient;


@SpringBootTest
public class loadBalancerClientTest {

    @Autowired
    LoadBalancerClient loadBalancerClient;
    DiscoveryClient discoveryClient;

    @Test
    void test() {

//        discoveryClient.getInstances("service-product");
//
        ServiceInstance choose = loadBalancerClient.choose("product-service");
        System.out.println("choose = " + choose.getHost() + ":" +  choose.getPort());
        choose = loadBalancerClient.choose("product-service");
        System.out.println("choose = " + choose.getHost() + ":" +  choose.getPort());
        choose = loadBalancerClient.choose("product-service");
        System.out.println("choose = " + choose.getHost() + ":" +  choose.getPort());
        choose = loadBalancerClient.choose("product-service");
        System.out.println("choose = " + choose.getHost() + ":" +  choose.getPort());
    }
}
