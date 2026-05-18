package com.ecommerce.service;

import com.ecommerce.dto.AppDtos.*;
import org.springframework.data.domain.Pageable;

import java.util.List;

public interface ProductService {
    ProductResponse createProduct(ProductRequest request);
    ProductResponse updateProduct(Long id, ProductRequest request);
    ProductResponse getProductById(Long id);
    PageResponse<ProductResponse> getAllProducts(Pageable pageable);
    PageResponse<ProductResponse> getProductsByCategory(Long categoryId, Pageable pageable);
    PageResponse<ProductResponse> searchProducts(String keyword, Pageable pageable);
    List<ProductResponse> getLatestProducts();
    void deleteProduct(Long id);
}
