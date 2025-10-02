package bs.feign.fallback;

import bbs.product.bean.Product;
import bs.feign.ProductFeignClient;
import org.springframework.stereotype.Component;

import java.math.BigDecimal;

@Component
public class ProductFeignClientFallback implements ProductFeignClient {
    @Override
    public Product getProductById(Long id) {
        System.out.println("商品服务调用失败，返回默认商品信息(兜底回调)");
        Product product = new Product();
        product.setId(id);
        product.setProductName("未知商品");
        product.setNum(0);
        product.setPrice(new BigDecimal(0));
        product.setNum(0);

        return product;
    }
}
