package com.flashsale.x.product.controller;

import com.flashsale.x.common.result.Result;
import com.flashsale.x.product.dto.ProductCreateRequest;
import com.flashsale.x.product.dto.ProductUpdateRequest;
import com.flashsale.x.product.service.ProductService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/admin/products")
public class AdminProductController {

    private final ProductService productService;

    @PostMapping
    public Result<Long> createProduct(@RequestBody @Valid ProductCreateRequest request) {
        return Result.success(productService.createProduct(request));
    }

    @PutMapping("/{id}")
    public Result<Void> updateProduct(@PathVariable Long id, @RequestBody @Valid ProductUpdateRequest request) {
        productService.updateProduct(id, request);
        return Result.success();
    }

    @PutMapping("/{id}/on-sale")
    public Result<Void> onSale(@PathVariable Long id) {
        productService.onSale(id);
        return Result.success();
    }

    @PutMapping("/{id}/off-sale")
    public Result<Void> offSale(@PathVariable Long id) {
        productService.offSale(id);
        return Result.success();
    }
}
