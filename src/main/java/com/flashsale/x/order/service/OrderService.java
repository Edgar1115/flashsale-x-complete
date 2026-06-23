package com.flashsale.x.order.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.flashsale.x.order.entity.Order;
import com.flashsale.x.order.vo.OrderDetailVO;

public interface OrderService extends IService<Order> {
    OrderDetailVO getByOrderNo(String orderNo);
    void pay(String orderNo);
    void cancel(String orderNo);
}
