package com.nisum.product.Service;

import com.nisum.product.Entity.Category;
import com.nisum.product.Entity.Product;
import com.nisum.product.Repository.CategoryRepository;
import com.nisum.product.Repository.ProductRepository;
import com.nisum.product.dto.ApiResponseDto;
import com.nisum.product.dto.ProductRequestDto;
import com.nisum.product.dto.ProductResponseDto;
import com.nisum.product.exception.CategoryNotFoundException;
import com.nisum.product.exception.ProductNotFoundException;
import jakarta.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Service
public class ProductServiceImpl implements ProductService {

    @Autowired
    private CategoryRepository categoryRepository;

    @Autowired
    private ProductRepository productRepository;



    @Override
    public ProductResponseDto createProduct(ProductRequestDto dto) {
        Product saveProduct = new Product();
        saveProduct.setProductName(dto.getProductName());
        saveProduct.setBrand(dto.getBrand());
        saveProduct.setPrice(dto.getPrice());
        saveProduct.setStockQuantity(dto.getStockQuantity());
        saveProduct.setDescription(dto.getDescription());
        saveProduct.setImageUrl(dto.getImageUrl());
        saveProduct.setStatus("ACTIVE");
        Optional<Category> categoryId = categoryRepository.findById(dto.getCategoryId());

        if (categoryId.isPresent()) {

            Category category = categoryId.get();
            saveProduct.setCategory(category);
        } else {
            throw new CategoryNotFoundException("Category not found");
        }

        productRepository.save(saveProduct);
        ProductResponseDto addProduct = new ProductResponseDto();
        addProduct.setProductId(saveProduct.getProductId());
        addProduct.setProductName(saveProduct.getProductName());
        addProduct.setPrice(saveProduct.getPrice());
        addProduct.setDescription(saveProduct.getDescription());
        addProduct.setBrand(saveProduct.getBrand());
        addProduct.setImageUrl(saveProduct.getImageUrl());
        addProduct.setStockQuantity(saveProduct.getStockQuantity());
        addProduct.setStatus(saveProduct.getStatus());
        addProduct.setCategoryName(saveProduct.getCategory().getCategoryName());

        return addProduct;
    }

    @Override
    public ProductResponseDto getProductById(Long productId) {
        Product existingProductDetails = null;
        Optional<Product> productDetails = productRepository.findById(productId);
        if (productDetails.isPresent()) {
            existingProductDetails = productDetails.get();
        } else {
            throw new ProductNotFoundException("Invalid Product Id" + productId);
        }

        ProductResponseDto getProducts = new ProductResponseDto();
        getProducts.setProductId(existingProductDetails.getProductId());
        getProducts.setProductName(existingProductDetails.getProductName());
        getProducts.setPrice(existingProductDetails.getPrice());
        getProducts.setDescription(existingProductDetails.getDescription());
        getProducts.setBrand(existingProductDetails.getBrand());
        getProducts.setImageUrl(existingProductDetails.getImageUrl());
        getProducts.setStockQuantity(existingProductDetails.getStockQuantity());
        getProducts.setStatus(existingProductDetails.getStatus());
        getProducts.setCategoryName(existingProductDetails.getCategory().getCategoryName());

        return getProducts;
    }

    @Override
    public List<ProductResponseDto> getAllProduct() {

        List<Product> products = productRepository.findAll();
        List<ProductResponseDto> productResponseDto = new ArrayList<>();

        for (Product product : products) {
            ProductResponseDto responseDto = new ProductResponseDto();
            responseDto.setProductId(product.getProductId());
            responseDto.setProductName(product.getProductName());
            responseDto.setDescription(product.getDescription());
            responseDto.setPrice(product.getPrice());
            responseDto.setBrand(product.getBrand());
            responseDto.setImageUrl(product.getImageUrl());
            responseDto.setStockQuantity(product.getStockQuantity());
            responseDto.setStatus(product.getStatus());
            responseDto.setCategoryName(product.getCategory().getCategoryName());

            productResponseDto.add(responseDto);

        }

        return productResponseDto;
    }

    @Override
    public List<ProductResponseDto> getProductsByCategoryId(Long categoryId) {
        Optional<Category> categoryDetails = categoryRepository.findById(categoryId);
        if (categoryDetails.isPresent()) {
            List<Product> products = productRepository.findByCategoryCategoryId(categoryId);
            List<ProductResponseDto> getProductByCategory = new ArrayList<>();
            for (Product product : products) {
                ProductResponseDto getProducts = new ProductResponseDto();
                getProducts.setProductId(product.getProductId());
                getProducts.setProductName(product.getProductName());
                getProducts.setPrice(product.getPrice());
                getProducts.setDescription(product.getDescription());
                getProducts.setBrand(product.getBrand());
                getProducts.setImageUrl(product.getImageUrl());
                getProducts.setStockQuantity(product.getStockQuantity());
                getProducts.setStatus(product.getStatus());
                getProducts.setCategoryName(product.getCategory().getCategoryName());

                getProductByCategory.add(getProducts);
            }

            return getProductByCategory;

        } else {
            throw new CategoryNotFoundException("Category not found");
        }
    }

    @Override
    @Transactional
    public ProductResponseDto updateProductById(Long productId, ProductRequestDto dto) {
        Optional<Product> productDetails = productRepository.findById(productId);
        Product existingProductDetails = null;
        if (productDetails.isPresent()) {
            existingProductDetails = productDetails.get();
            existingProductDetails.setProductName(dto.getProductName());
            existingProductDetails.setPrice(dto.getPrice());
            existingProductDetails.setDescription(dto.getDescription());
            existingProductDetails.setBrand(dto.getBrand());
            existingProductDetails.setImageUrl(dto.getImageUrl());
            existingProductDetails.setStatus("ACTIVE");
            existingProductDetails.setStockQuantity(dto.getStockQuantity());
            productRepository.save(existingProductDetails);


        } else {
            throw new ProductNotFoundException("Invalid product id");
        }

        ProductResponseDto updateProductResponseDto = new ProductResponseDto();
        updateProductResponseDto.setProductId(existingProductDetails.getProductId());
        updateProductResponseDto.setProductName(existingProductDetails.getProductName());
        updateProductResponseDto.setBrand(existingProductDetails.getBrand());
        updateProductResponseDto.setPrice(existingProductDetails.getPrice());
        updateProductResponseDto.setDescription(existingProductDetails.getDescription());
        updateProductResponseDto.setStockQuantity(existingProductDetails.getStockQuantity());
        updateProductResponseDto.setStatus(existingProductDetails.getStatus());
        updateProductResponseDto.setImageUrl(existingProductDetails.getImageUrl());
        updateProductResponseDto.setCategoryName(existingProductDetails.getCategory().getCategoryName());

        return updateProductResponseDto;
    }

    @Override
    public ApiResponseDto deleteByProductId(Long productId) {

        productRepository.deleteById(productId);
        ApiResponseDto apiResponseDto = new ApiResponseDto();
        apiResponseDto.setStatus("SUCCESS");
        apiResponseDto.setMessage("Product deleted successfully");

        return apiResponseDto;

    }


}




