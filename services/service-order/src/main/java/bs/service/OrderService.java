package bs.service;


import bbs.order.bean.Order;

public interface OrderService {

    Order createOrder(Long productId, Long userId);
}
