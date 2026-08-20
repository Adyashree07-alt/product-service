package com.nisum.product.dto;

import jakarta.validation.constraints.NotBlank;
import lombok.Data;

@Data
public class CategoryRequestDto {

    @NotBlank(message="Category name is mandatory")
    private String categoryName;

    private String description;

}
