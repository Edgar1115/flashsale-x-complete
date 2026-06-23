package com.flashsale.x.seckill.service.impl;

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.flashsale.x.common.exception.BizException;
import com.flashsale.x.common.page.PageResult;
import com.flashsale.x.common.result.ResultCode;
import com.flashsale.x.order.entity.Order;
import com.flashsale.x.order.service.OrderService;
import com.flashsale.x.seckill.dto.SeckillProductCreateRequest;
import com.flashsale.x.seckill.dto.SeckillOrderRequest;
import com.flashsale.x.seckill.entity.SeckillProduct;
import com.flashsale.x.seckill.mapper.SeckillProductMapper;
import com.flashsale.x.seckill.service.SeckillProductService;
import com.flashsale.x.seckill.vo.SeckillProductVO;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class SeckillProductServiceImpl extends ServiceImpl<SeckillProductMapper, SeckillProduct> implements SeckillProductService {

    private final OrderService orderService;

    @Override
    public Long createSeckillProduct(SeckillProductCreateRequest request) {
        if (!request.getEndTime().isAfter(request.getStartTime())) {
            throw new BizException(ResultCode.PARAM_ERROR, "结束时间必须晚于开始时间");
        }
        SeckillProduct item = new SeckillProduct();
        item.setProductId(request.getProductId());
        item.setSeckillPrice(request.getSeckillPrice());
        item.setTotalStock(request.getTotalStock());
        item.setAvailableStock(request.getTotalStock());
        item.setStartTime(request.getStartTime());
        item.setEndTime(request.getEndTime());
        item.setVersion(0);
        save(item);
        return item.getId();
    }

    @Override
    public PageResult<SeckillProductVO> listSeckillProducts(Long page, Long size) {
        Page<SeckillProduct> pageParam = new Page<>(page, size);
        Page<SeckillProduct> result = this.page(pageParam);
        List<SeckillProductVO> records = result.getRecords().stream().map(SeckillProductVO::from).toList();
        return PageResult.of(result.getTotal(), result.getCurrent(), result.getSize(), records);
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public String placeOrder(SeckillOrderRequest request) {
        SeckillProduct seckillProduct = getById(request.getSeckillProductId());
        if (seckillProduct == null) {
            throw new BizException(ResultCode.NOT_FOUND, "秒杀商品不存在");
        }
        LocalDateTime now = LocalDateTime.now();
        if (now.isBefore(seckillProduct.getStartTime())) {
            throw new BizException(ResultCode.CONFLICT, "秒杀活动未开始");
        }
        if (now.isAfter(seckillProduct.getEndTime())) {
            throw new BizException(ResultCode.CONFLICT, "秒杀活动已结束");
        }
        int affected = baseMapper.deductStock(request.getSeckillProductId());
        if (affected <= 0) {
            throw new BizException(ResultCode.CONFLICT, "库存不足");
        }
        String orderNo = "FS" + UUID.randomUUID().toString().replace("-", "").substring(0, 20).toUpperCase();
        Order order = new Order();
        order.setOrderNo(orderNo);
        order.setUserId(request.getUserId());
        order.setProductId(seckillProduct.getProductId());
        order.setSeckillProductId(seckillProduct.getId());
        order.setQuantity(1);
        order.setTotalAmount(seckillProduct.getSeckillPrice());
        order.setStatus(0);
        order.setCreatedAt(LocalDateTime.now());
        order.setPayDeadline(LocalDateTime.now().plusMinutes(15));
        orderService.save(order);
        return orderNo;
    }
}
