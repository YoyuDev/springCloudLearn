package bs.service.impl;

import bbs.order.bean.Order;
import bbs.product.bean.Product;

import bs.feign.ProductFeignClient;
import bs.service.OrderService;
import com.alibaba.csp.sentinel.annotation.SentinelResource;
import com.alibaba.csp.sentinel.slots.block.BlockException;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.cloud.client.ServiceInstance;
import org.springframework.cloud.client.discovery.DiscoveryClient;
import org.springframework.cloud.client.loadbalancer.LoadBalancerClient;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import java.math.BigDecimal;
import java.util.Arrays;
import java.util.List;

@Slf4j
@Service
public class OrderServiceImpl implements OrderService {

    @Autowired
    DiscoveryClient discoveryClient;
    @Autowired
    RestTemplate restTemplate;
    @Autowired
    LoadBalancerClient loadBalancerClient;

    @Autowired
    ProductFeignClient productFeignClient;
    //正常调用
//    @Override
//    public Order createOrder(Long productId, Long userId) {
//        Product product = getProductFromRemote(productId);
//        Order order = new Order();
//        order.setId(productId);
//        order.setUserId(userId);
//        // 总金额
//        order.setTotalAmount(product.getPrice().multiply(new BigDecimal(product.getNum())));
//        order.setNickName("张三");
//        order.setAddress("上海");
//        // 获取商品信息
//        order.setProductList(Arrays.asList(product));
//    return order;
//    }
//
//
//    private Product getProductFromRemote(Long productId) {
//
//        //  获取商品信息所在的IP与端口
//        List<ServiceInstance> instances = discoveryClient.getInstances("product-service");
//
//        ServiceInstance instance = instances.get(0);
//        //远程URL
//        String url = "http://" + instance.getHost() + ":" + instance.getPort() + "/product/" + productId;
//        log.info("远程请求：{}",url);
//        //给远程发送请求
//        Product product = restTemplate.getForObject(url, Product.class);
//
//        return product;
//    }

    //进阶2：负载均衡调用
//    @Override
//    public Order createOrder(Long productId, Long userId) {
//        Product product = getProductFromRemote(productId);
//        Order order = new Order();
//        order.setId(productId);
//        order.setUserId(userId);
//        // 总金额
//        order.setTotalAmount(product.getPrice().multiply(new BigDecimal(product.getNum())));
//        order.setNickName("张三");
//        order.setAddress("上海");
//        // 获取商品信息
//        order.setProductList(Arrays.asList(product));
//        return order;
//    }
//
//
//    private Product getProductFromRemote(Long productId) {
//
//        //  获取商品信息所在的IP与端口
//        ServiceInstance instance = loadBalancerClient.choose("product-service");
//        //远程URL
//        String url = "http://" + instance.getHost() + ":" + instance.getPort() + "/product/" + productId;
//        log.info("远程请求：{}",url);
//        //给远程发送请求
//        Product product = restTemplate.getForObject(url, Product.class);
//
//        return product;
//    }

    //进阶3：注释负载均衡
    @SentinelResource(value = "createOrder", blockHandler = "createOrderFallback") // sentinel
    @Override
    public Order createOrder(Long productId, Long userId) {
        // 使用restTemplate获取商品信息
//        Product product = getProductFromRemoteZhuShi(productId);
        Product product = productFeignClient.getProductById(productId);
        Order order = new Order();
        order.setId(productId);
        order.setUserId(userId);
        // 总金额
        order.setTotalAmount(product.getPrice().multiply(new BigDecimal(product.getNum())));
        order.setNickName("张三");
        order.setAddress("上海");
        // 获取商品信息
        order.setProductList(Arrays.asList(product));
        return order;
    }

    //兜底回调
    public Order createOrderFallback(Long productId, Long userId, BlockException e) {
        Order order = new Order();
        order.setId(productId);
        order.setUserId(userId);
        order.setTotalAmount(new BigDecimal(0));
        order.setNickName("未知用户");
        order.setAddress("限流异常: " + e.getClass().getSimpleName());
        return order;
    }


    private Product getProductFromRemoteZhuShi(Long productId) {
        String url = "http://product-service/product/" + productId;
        //给远程发送请求(product-service会被动态替换为ip+port)
        Product product = restTemplate.getForObject(url, Product.class);
        log.info("远程请求：{}",url);
        return product;
    }
}