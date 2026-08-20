package com.nisum.product.dto;

import lombok.Data;

import java.math.BigDecimal;

@Data
public class ProductResponseDto {

    private Long productId;

    private String productName;

    private String description;

    private BigDecimal price;

    private Integer stockQuantity;

    private String imageUrl;

    private String brand;

    private String categoryName;

    private String status;

}
