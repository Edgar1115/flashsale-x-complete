package com.flashsale.x.seckill.dto;

import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Data
public class SeckillOrderRequest {
    @NotNull(message = "秒杀商品ID不能为空")
    private Long seckillProductId;

    @NotNull(message = "用户ID不能为空")
    private Long userId;
}
