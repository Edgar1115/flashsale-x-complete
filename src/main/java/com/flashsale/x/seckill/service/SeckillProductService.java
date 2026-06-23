package com.flashsale.x.seckill.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.flashsale.x.common.page.PageResult;
import com.flashsale.x.seckill.dto.SeckillProductCreateRequest;
import com.flashsale.x.seckill.dto.SeckillOrderRequest;
import com.flashsale.x.seckill.entity.SeckillProduct;
import com.flashsale.x.seckill.vo.SeckillProductVO;

public interface SeckillProductService extends IService<SeckillProduct> {
    Long createSeckillProduct(SeckillProductCreateRequest request);
    PageResult<SeckillProductVO> listSeckillProducts(Long page, Long size);
    String placeOrder(SeckillOrderRequest request);
}
