package com.nisum.product.Controller;

import com.nisum.product.Service.ProductService;
import com.nisum.product.dto.ApiResponseDto;
import com.nisum.product.dto.ProductRequestDto;
import com.nisum.product.dto.ProductResponseDto;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/products")
@CrossOrigin(origins = "http://localhost:5173")
public class ProductController {

    @Autowired
    ProductService productService;

    @PostMapping("/createProduct")
    public ResponseEntity<ProductResponseDto> createProduct(@Valid @RequestBody ProductRequestDto dto) {
        ProductResponseDto productCreated = productService.createProduct(dto);
        return ResponseEntity.ok().body(productCreated);

    }

    @GetMapping("/getProductById/{productId}")
    public ResponseEntity<ProductResponseDto> getProductById(@PathVariable Long productId) {
        ProductResponseDto getProduct = productService.getProductById(productId);
        return ResponseEntity.ok().body(getProduct);
    }

    @PutMapping("/updateProductById/{productId}")
    public ResponseEntity<ProductResponseDto> updateProductById(@PathVariable Long productId,
                                                                @Valid @RequestBody ProductRequestDto dto) {
        ProductResponseDto updateProduct = productService.updateProductById(productId, dto);
        return ResponseEntity.ok().body(updateProduct);
    }

    @GetMapping("/getAllProduct")
    public ResponseEntity<List<ProductResponseDto>> getAllProduct() {
        List<ProductResponseDto> getProducts = productService.getAllProduct();
        return ResponseEntity.ok().body(getProducts);
    }

    @DeleteMapping("/deleteByProductId/{productId}")
    public ResponseEntity<ApiResponseDto> deleteByProductId(@PathVariable Long productId) {
        ApiResponseDto deleteProduct = productService.deleteByProductId(productId);
        return ResponseEntity.ok().body(deleteProduct);
    }

    @GetMapping("/getProductsByCategoryId/{categoryId}")

    public ResponseEntity<List<ProductResponseDto>> getProductsByCategoryId(@PathVariable Long categoryId) {
        List<ProductResponseDto> getProducts = productService.getProductsByCategoryId(categoryId);
        return ResponseEntity.ok().body(getProducts);
    }

}
