package bs.service.impl;


import bbs.product.bean.Product;
import bs.service.ProductService;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.util.concurrent.TimeUnit;

@Service
public class ProductServiceImpl implements ProductService {
    @Override
    public Product getProductById(Long productId) {
        Product product = new Product();
        product.setId(productId);
        product.setPrice(new BigDecimal(50));
        product.setProductName("测试商品");
        product.setNum(100);
//        //模拟睡眠2 s
//        try {
//            TimeUnit.SECONDS.sleep(7);
//        }
//        catch (InterruptedException e) {
//            e.printStackTrace();
//        }

        return product;
    }
}
