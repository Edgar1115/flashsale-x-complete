package com.flashsale.x.product.controller;

import com.flashsale.x.common.page.PageResult;
import com.flashsale.x.common.result.Result;
import com.flashsale.x.product.service.ProductService;
import com.flashsale.x.product.vo.ProductDetailVO;
import com.flashsale.x.product.vo.ProductListItemVO;
import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import lombok.RequiredArgsConstructor;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

@Validated
@RestController
@RequiredArgsConstructor
public class ProductController {

    private final ProductService productService;

    @GetMapping("/api/health")
    public Result<String> health() {
        return Result.success("FlashSale-X is running");
    }

    @GetMapping("/api/products")
    public Result<PageResult<ProductListItemVO>> listProducts(
            @RequestParam(required = false) Long categoryId,
            @RequestParam(required = false) String keyword,
            @RequestParam(required = false, defaultValue = "1") Integer status,
            @RequestParam(defaultValue = "1") @Min(value = 1, message = "页码不能小于1") Long page,
            @RequestParam(defaultValue = "10") @Min(value = 1, message = "每页数量不能小于1") @Max(value = 100, message = "每页数量不能大于100") Long size) {
        return Result.success(productService.listProducts(categoryId, keyword, status, page, size));
    }

    @GetMapping("/api/products/{id}")
    public Result<ProductDetailVO> getProductDetail(@PathVariable Long id) {
        return Result.success(productService.getProductDetail(id));
    }
}
