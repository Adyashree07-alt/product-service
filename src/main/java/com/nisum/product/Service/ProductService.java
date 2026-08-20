package com.nisum.product.Service;

import com.nisum.product.dto.ApiResponseDto;
import com.nisum.product.dto.ProductRequestDto;
import com.nisum.product.dto.ProductResponseDto;

import java.util.List;

public interface ProductService {

    ProductResponseDto createProduct(ProductRequestDto dto);

    ProductResponseDto getProductById(Long productId);

    List<ProductResponseDto> getAllProduct();

    List<ProductResponseDto> getProductsByCategoryId(Long categoryId);

    ProductResponseDto updateProductById(Long productId, ProductRequestDto dto);

    ApiResponseDto deleteByProductId(Long productId);
}
