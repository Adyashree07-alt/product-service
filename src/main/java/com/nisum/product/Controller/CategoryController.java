package com.nisum.product.Controller;

import com.nisum.product.Entity.Category;
import com.nisum.product.Service.CategoryService;
import com.nisum.product.dto.ApiResponseDto;
import com.nisum.product.dto.CategoryRequestDto;
import com.nisum.product.dto.CategoryResponseDto;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/category") //maps http request to controller or specific method
@CrossOrigin(origins = "http://localhost:5173")
public class CategoryController {


    @Autowired
    private CategoryService categoryService;

    @PostMapping("/createCategory")
    public ResponseEntity<ApiResponseDto> createCategory(@Valid @RequestBody CategoryRequestDto dto) {
        ApiResponseDto createdCategory = categoryService.createCategory(dto);
        return ResponseEntity.ok().body(createdCategory);
    }

    @GetMapping("/getCategoryById/{categoryId}")
    public ResponseEntity<CategoryResponseDto> getCategoryById(@PathVariable Long categoryId) {
        CategoryResponseDto getCategory = categoryService.getCategoryById(categoryId);
        return ResponseEntity.ok().body(getCategory);
    }

    @PutMapping("/updateCategoryById/{categoryId}")
    public ResponseEntity<ApiResponseDto> updateCategoryById(@PathVariable Long categoryId,
                                                             @Valid @RequestBody CategoryRequestDto dto) {
        ApiResponseDto updateCategory = categoryService.updateCategoryById(categoryId, dto);
        return ResponseEntity.ok().body(updateCategory);
    }

    @DeleteMapping("/deleteByCategoryId/{categoryId}")
    public ResponseEntity<ApiResponseDto> deleteByCategoryId(@PathVariable Long categoryId) {

        ApiResponseDto deleteCategory = categoryService.deleteByCategoryId(categoryId);
        return ResponseEntity.ok().body(deleteCategory);
    }

    @GetMapping("/getAllCategories")
    public ResponseEntity<List<CategoryResponseDto>> getAllCategories() {
        List<CategoryResponseDto> categories = categoryService.getAllCategories();
        return ResponseEntity.ok().body(categories);
    }
}
