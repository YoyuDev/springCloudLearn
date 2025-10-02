package bs.feign;

import bbs.product.bean.Product;
import bs.feign.fallback.ProductFeignClientFallback;
import feign.Logger;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.context.annotation.Bean;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

@FeignClient(name = "product-service", fallback = ProductFeignClientFallback.class)  // 指定服务名称(feign客户端) 兜底回调类
public interface ProductFeignClient {



    // 指定远程服务调用的接口
    //MVC注解的两套使用逻辑
    // 1. 标注在Controller上，是接受这样的请求
    // 2. 标注在FeignCLient上，是发送这样的请求
    @GetMapping("/product/{id}")
    Product getProductById(@PathVariable("id") Long id);


}
