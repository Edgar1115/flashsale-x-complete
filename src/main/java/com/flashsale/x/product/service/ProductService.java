package com.flashsale.x.product.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.flashsale.x.common.page.PageResult;
import com.flashsale.x.product.dto.ProductCreateRequest;
import com.flashsale.x.product.dto.ProductUpdateRequest;
import com.flashsale.x.product.entity.Product;
import com.flashsale.x.product.vo.ProductDetailVO;
import com.flashsale.x.product.vo.ProductListItemVO;

public interface ProductService extends IService<Product> {
    PageResult<ProductListItemVO> listProducts(Long categoryId, String keyword, Integer status, Long page, Long size);
    ProductDetailVO getProductDetail(Long id);
    Long createProduct(ProductCreateRequest request);
    void updateProduct(Long id, ProductUpdateRequest request);
    void onSale(Long id);
    void offSale(Long id);
}
