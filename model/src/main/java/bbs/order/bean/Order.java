package bbs.order.bean;

import bbs.product.bean.Product;
import lombok.Data;

import java.math.BigDecimal;
import java.util.List;


@Data
public class Order {

    private Long id;
    private Long userId;
    private BigDecimal totalAmount;
    private String nickName;
    private String address;
    private List<Product> productList;

}
