package com.nisum.product.Service;

import com.nisum.product.dto.ApiResponseDto;
import com.nisum.product.dto.CategoryRequestDto;
import com.nisum.product.dto.CategoryResponseDto;

import java.util.List;

public interface CategoryService {

    ApiResponseDto createCategory(CategoryRequestDto dto);

    List<CategoryResponseDto> getAllCategories();

    CategoryResponseDto getCategoryById(Long categoryId);

    ApiResponseDto updateCategoryById(Long categoryId, CategoryRequestDto dto);

    ApiResponseDto deleteByCategoryId(Long categoryId);

}
