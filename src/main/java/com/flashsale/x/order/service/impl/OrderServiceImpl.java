package com.flashsale.x.order.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.flashsale.x.common.exception.BizException;
import com.flashsale.x.common.result.ResultCode;
import com.flashsale.x.order.entity.Order;
import com.flashsale.x.order.mapper.OrderMapper;
import com.flashsale.x.order.service.OrderService;
import com.flashsale.x.order.vo.OrderDetailVO;
import org.springframework.stereotype.Service;

@Service
public class OrderServiceImpl extends ServiceImpl<OrderMapper, Order> implements OrderService {

    @Override
    public OrderDetailVO getByOrderNo(String orderNo) {
        return OrderDetailVO.from(getOrderOrThrow(orderNo));
    }

    @Override
    public void pay(String orderNo) {
        Order order = getOrderOrThrow(orderNo);
        if (order.getStatus() != 0) {
            throw new BizException(ResultCode.CONFLICT, "只有待支付订单可以支付");
        }
        order.setStatus(1);
        updateById(order);
    }

    @Override
    public void cancel(String orderNo) {
        Order order = getOrderOrThrow(orderNo);
        if (order.getStatus() != 0) {
            throw new BizException(ResultCode.CONFLICT, "只有待支付订单可以取消");
        }
        order.setStatus(2);
        updateById(order);
    }

    private Order getOrderOrThrow(String orderNo) {
        LambdaQueryWrapper<Order> queryWrapper = new LambdaQueryWrapper<>();
        queryWrapper.eq(Order::getOrderNo, orderNo);
        Order order = getOne(queryWrapper);
        if (order == null) {
            throw new BizException(ResultCode.NOT_FOUND, "订单不存在");
        }
        return order;
    }
}
