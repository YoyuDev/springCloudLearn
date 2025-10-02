package bs.controller;


import bbs.product.bean.Product;
import bs.service.ProductService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/product")
public class ProductController {

    @Autowired
    ProductService productService;

    //查询商品信息
    @GetMapping("/product/{id}")
    public Product getProduct(@PathVariable("id") Long productId) {

        Product product = productService.getProductById(productId);
        System.out.println("查询商品信息：" + product);
        return product;
    }
}
