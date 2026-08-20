package com.nisum.product.Service;

import com.nisum.product.Entity.Category;
import com.nisum.product.Repository.CategoryRepository;
import com.nisum.product.dto.ApiResponseDto;
import com.nisum.product.dto.CategoryRequestDto;
import com.nisum.product.dto.CategoryResponseDto;
import com.nisum.product.exception.CategoryNotFoundException;
import jakarta.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Service
public class CategoryServiceImpl implements CategoryService {

    @Autowired
    private CategoryRepository categoryRepository;

    @Override
    public ApiResponseDto createCategory(CategoryRequestDto dto) {

        Category category = new Category();
        category.setCategoryName(dto.getCategoryName());
        category.setDescription(dto.getDescription());
        category.setStatus("ACTIVE");
        categoryRepository.save(category);

        ApiResponseDto categoryResponse = new ApiResponseDto();
        categoryResponse.setStatus("SUCCESS");
        categoryResponse.setMessage("Category created successfully");

        return categoryResponse;

    }

    @Override
    public List<CategoryResponseDto> getAllCategories() {

        List<Category> categories = categoryRepository.findAll();
        List<CategoryResponseDto> response = new ArrayList<>();

        for (Category category : categories) {
            CategoryResponseDto getCategories = new CategoryResponseDto();
            getCategories.setCategoryId(category.getCategoryId());
            getCategories.setCategoryName(category.getCategoryName());
            getCategories.setDescription(category.getDescription());

            response.add(getCategories);
        }

        return response;

    }

    @Override
    public CategoryResponseDto getCategoryById(Long categoryId) {

        Category existingCategoryDetails = null;
        Optional<Category> categoryDetails = categoryRepository.findById(categoryId);

        if (categoryDetails.isPresent()) {
            existingCategoryDetails = categoryDetails.get();
        } else {
            throw new CategoryNotFoundException("Category not found with id " + categoryId);
        }

        CategoryResponseDto responseDto = new CategoryResponseDto();
        responseDto.setCategoryId(existingCategoryDetails.getCategoryId());
        responseDto.setCategoryName(existingCategoryDetails.getCategoryName());
        responseDto.setDescription(existingCategoryDetails.getDescription());
        return responseDto;
    }

    @Override
    @Transactional
    public ApiResponseDto updateCategoryById(Long categoryId, CategoryRequestDto dto) {

        Optional<Category> categoryDetails = categoryRepository.findById(categoryId);

        if (categoryDetails.isPresent()) {
            Category existingCategoryDetails = categoryDetails.get();
            existingCategoryDetails.setCategoryName(dto.getCategoryName());
            existingCategoryDetails.setDescription(dto.getDescription());
            categoryRepository.save(existingCategoryDetails);
        } else {
            throw new CategoryNotFoundException("Invalid category");
        }

        ApiResponseDto updatedCategory = new ApiResponseDto();
        updatedCategory.setStatus("SUCCESS");
        updatedCategory.setMessage("Category updated successfully");

        return updatedCategory;
    }

    @Override
    public ApiResponseDto deleteByCategoryId(Long categoryId) {

        categoryRepository.deleteById(categoryId);
        ApiResponseDto deleteCategory = new ApiResponseDto();
        deleteCategory.setStatus("SUCCESS");
        deleteCategory.setMessage("Category deleted successfully..");

        return deleteCategory;

    }
}
