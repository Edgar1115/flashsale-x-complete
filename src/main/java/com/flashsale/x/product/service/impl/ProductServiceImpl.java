package com.flashsale.x.product.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.flashsale.x.common.exception.BizException;
import com.flashsale.x.common.page.PageResult;
import com.flashsale.x.common.result.ResultCode;
import com.flashsale.x.product.dto.ProductCreateRequest;
import com.flashsale.x.product.dto.ProductUpdateRequest;
import com.flashsale.x.product.entity.Product;
import com.flashsale.x.product.mapper.ProductMapper;
import com.flashsale.x.product.service.ProductService;
import com.flashsale.x.product.vo.ProductDetailVO;
import com.flashsale.x.product.vo.ProductListItemVO;
import org.springframework.stereotype.Service;
import org.springframework.util.StringUtils;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class ProductServiceImpl extends ServiceImpl<ProductMapper, Product> implements ProductService {

    @Override
    public PageResult<ProductListItemVO> listProducts(Long categoryId, String keyword, Integer status, Long page, Long size) {
        LambdaQueryWrapper<Product> queryWrapper = new LambdaQueryWrapper<>();
        queryWrapper.eq(categoryId != null, Product::getCategoryId, categoryId);
        queryWrapper.eq(status != null, Product::getStatus, status);
        queryWrapper.like(StringUtils.hasText(keyword), Product::getName, keyword);
        queryWrapper.orderByDesc(Product::getCreatedAt);

        Page<Product> pageParam = new Page<>(page, size);
        Page<Product> productPage = this.page(pageParam, queryWrapper);

        List<ProductListItemVO> records = productPage.getRecords()
                .stream()
                .map(ProductListItemVO::from)
                .toList();

        return PageResult.of(productPage.getTotal(), productPage.getCurrent(), productPage.getSize(), records);
    }

    @Override
    public ProductDetailVO getProductDetail(Long id) {
        Product product = getById(id);
        if (product == null) {
            throw new BizException(ResultCode.NOT_FOUND, "商品不存在");
        }
        return ProductDetailVO.from(product);
    }

    @Override
    public Long createProduct(ProductCreateRequest request) {
        Product product = new Product();
        product.setName(request.getName());
        product.setCategoryId(request.getCategoryId());
        product.setPrice(request.getPrice());
        product.setStock(request.getStock());
        product.setVersion(0);
        product.setStatus(request.getStatus());
        product.setCoverUrl(request.getCoverUrl());
        product.setDescription(request.getDescription());
        product.setCreatedAt(LocalDateTime.now());
        product.setUpdatedAt(LocalDateTime.now());
        save(product);
        return product.getId();
    }

    @Override
    public void updateProduct(Long id, ProductUpdateRequest request) {
        Product oldProduct = getById(id);
        if (oldProduct == null) {
            throw new BizException(ResultCode.NOT_FOUND, "商品不存在");
        }
        oldProduct.setName(request.getName());
        oldProduct.setCategoryId(request.getCategoryId());
        oldProduct.setPrice(request.getPrice());
        oldProduct.setStock(request.getStock());
        oldProduct.setStatus(request.getStatus());
        oldProduct.setCoverUrl(request.getCoverUrl());
        oldProduct.setDescription(request.getDescription());
        oldProduct.setUpdatedAt(LocalDateTime.now());
        updateById(oldProduct);
    }

    @Override
    public void onSale(Long id) {
        changeStatus(id, 1);
    }

    @Override
    public void offSale(Long id) {
        changeStatus(id, 0);
    }

    private void changeStatus(Long id, Integer status) {
        Product product = getById(id);
        if (product == null) {
            throw new BizException(ResultCode.NOT_FOUND, "商品不存在");
        }
        product.setStatus(status);
        product.setUpdatedAt(LocalDateTime.now());
        updateById(product);
    }
}
