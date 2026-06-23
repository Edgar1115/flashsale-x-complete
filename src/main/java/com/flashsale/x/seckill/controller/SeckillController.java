package com.flashsale.x.seckill.controller;

import com.flashsale.x.common.page.PageResult;
import com.flashsale.x.common.result.Result;
import com.flashsale.x.seckill.dto.SeckillOrderRequest;
import com.flashsale.x.seckill.dto.SeckillProductCreateRequest;
import com.flashsale.x.seckill.service.SeckillProductService;
import com.flashsale.x.seckill.vo.SeckillProductVO;
import jakarta.validation.Valid;
import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import lombok.RequiredArgsConstructor;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

@Validated
@RestController
@RequiredArgsConstructor
public class SeckillController {

    private final SeckillProductService seckillProductService;

    @PostMapping("/api/admin/seckill-products")
    public Result<Long> createSeckillProduct(@RequestBody @Valid SeckillProductCreateRequest request) {
        return Result.success(seckillProductService.createSeckillProduct(request));
    }

    @GetMapping("/api/seckill-products")
    public Result<PageResult<SeckillProductVO>> listSeckillProducts(
            @RequestParam(defaultValue = "1") @Min(1) Long page,
            @RequestParam(defaultValue = "10") @Min(1) @Max(100) Long size) {
        return Result.success(seckillProductService.listSeckillProducts(page, size));
    }

    @PostMapping("/api/seckill/order")
    public Result<String> placeOrder(@RequestBody @Valid SeckillOrderRequest request) {
        return Result.success(seckillProductService.placeOrder(request));
    }
}
