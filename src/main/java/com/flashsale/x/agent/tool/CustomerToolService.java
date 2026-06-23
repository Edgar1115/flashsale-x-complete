package com.flashsale.x.agent.tool;

import com.flashsale.x.order.service.OrderService;
import com.flashsale.x.product.service.ProductService;
import com.flashsale.x.product.vo.ProductDetailVO;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class CustomerToolService {

    private final ProductService productService;
    private final OrderService orderService;

    public String queryStock(Long productId) {
        ProductDetailVO product = productService.getProductDetail(productId);
        return "商品" + product.getName() + "当前库存为" + product.getStock();
    }

    public String queryOrder(String orderNo) {
        return "订单状态码为" + orderService.getByOrderNo(orderNo).getStatus() + "，0待支付，1已支付，2已取消，3已退款";
    }

    public String queryLogistics(String orderNo) {
        return "订单" + orderNo + "物流状态：仓库已接单，等待发货。";
    }

    public String cancelOrder(String orderNo) {
        orderService.cancel(orderNo);
        return "订单" + orderNo + "已取消。";
    }
}
