package com.nisum.product.dto;

import jakarta.validation.constraints.*;
import lombok.Data;

import java.math.BigDecimal;

@Data
public class ProductRequestDto {

    @NotBlank(message = "Product name is mandatory")
    private String productName;

    private String description;

    @NotNull(message = "price is mandatory")
    @Positive(message = "Price must be greater than zero")
    private BigDecimal price;

    @NotNull(message = "Stock quantity is mandatory")
    @Min(value = 0, message = "Stock quantity must be zero or greater")
    private Integer stockQuantity;

    private String imageUrl;

    @NotBlank(message = "Brand is mandatory")
    private String brand;

    @NotNull(message = "Category Id is mandatory")
    private Long categoryId;
}
