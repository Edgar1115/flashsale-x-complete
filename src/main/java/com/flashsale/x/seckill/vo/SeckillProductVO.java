package com.flashsale.x.seckill.vo;

import com.flashsale.x.seckill.entity.SeckillProduct;
import lombok.Data;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Data
public class SeckillProductVO {
    private Long id;
    private Long productId;
    private BigDecimal seckillPrice;
    private Integer totalStock;
    private Integer availableStock;
    private LocalDateTime startTime;
    private LocalDateTime endTime;

    public static SeckillProductVO from(SeckillProduct item) {
        SeckillProductVO vo = new SeckillProductVO();
        vo.setId(item.getId());
        vo.setProductId(item.getProductId());
        vo.setSeckillPrice(item.getSeckillPrice());
        vo.setTotalStock(item.getTotalStock());
        vo.setAvailableStock(item.getAvailableStock());
        vo.setStartTime(item.getStartTime());
        vo.setEndTime(item.getEndTime());
        return vo;
    }
}
