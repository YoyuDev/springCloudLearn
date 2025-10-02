package bs.controller;


import bbs.order.bean.Order;
import bs.properties.orderProperties;
import bs.service.OrderService;
import com.alibaba.csp.sentinel.annotation.SentinelResource;
import com.alibaba.csp.sentinel.slots.block.BlockException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.cloud.client.discovery.EnableDiscoveryClient;
import org.springframework.cloud.context.config.annotation.RefreshScope;
import org.springframework.cloud.openfeign.EnableFeignClients;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.math.BigDecimal;

//@RefreshScope // 动态刷新配置中心
// @SentinelResource("createOrder") // sentinel - 这个注解应该移除，避免与service层的冲突
@RestController
@RequestMapping("/order")
public class OrderController {

    @Autowired
    OrderService orderService;

//    //配置中心
//    @Value("${order.timeout}")
//    String orderTimeout;
//    @Value("${order.auto-confirm}")
//    String orderAutoConfirm;


//    // 获取配置信息
//    @GetMapping("/config")
//    public String getConfig() {
//        return "timeout:" + orderTimeout + " autoConfirm:
//    @GetMapping("/config")" + orderAutoConfirm;
//    }

    @Autowired
    orderProperties OrderProperties;



    // 获取配置信息

    @GetMapping("/config")
    public String getConfig() {
        return "timeout:" + OrderProperties.getTimeout() + " autoConfirm:" + OrderProperties.getAutoConfirm();
    }
    // 创建订单
    @GetMapping("/create")
    public Order createOrder(@RequestParam("userId") Long userId, @RequestParam("productId") Long productId) {
       Order order = orderService.createOrder(productId, userId);
       return order;
    }
    //创建秒杀订单
    @GetMapping("/create_kill")
    @SentinelResource( value = "createKill", blockHandler = "createOrderKillBack")

    public Order createOrderKill(@RequestParam("userId") Long userId, @RequestParam("productId") Long productId) {
        Order order = orderService.createOrder(productId, userId);
        order.setId(Long.MAX_VALUE); // 设置订单id为最大值
        return order;
    }
    public Order createOrderKillBack(Long userId,Long productId, BlockException e) {
        System.out.println("兜底回调 ");
        Order order = new Order();
        order.setUserId(userId);
        order.setNickName("未知用户");
        order.setId(productId);
        order.setAddress("限流异常: " + e.getClass());
        order.setTotalAmount(new BigDecimal(0));
        order.setProductList(null);
        return order;
    }

    //读、写
    @GetMapping("/writeDb")
    public String writeDb() {
        return "writeDb success";
    }

    @GetMapping("/readDb")
    public String readDb() {
        System.out.println("readDb");
        return "readDb success";
    }
}