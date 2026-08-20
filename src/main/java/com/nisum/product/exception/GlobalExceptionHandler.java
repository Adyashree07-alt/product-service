package com.nisum.product.exception;

import com.nisum.product.dto.ErrorResponseDto;
import jakarta.servlet.http.HttpServletRequest;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.time.LocalDateTime;

@RestControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(CategoryNotFoundException.class)
    public ResponseEntity<ErrorResponseDto> handleCategoryException(CategoryNotFoundException ex,
                                                                    HttpServletRequest request) {
        ErrorResponseDto response = new ErrorResponseDto();
        response.setMessage(ex.getMessage());
        response.setPath(request.getRequestURI());
        response.setTimestamp(LocalDateTime.now());
        response.setStatus(400);
        response.setError("Bad request");
        return ResponseEntity.status(400).body(response);


    }

    @ExceptionHandler(ProductNotFoundException.class)
    public ResponseEntity<ErrorResponseDto> handleProductException(ProductNotFoundException ex,
                                                                   HttpServletRequest request) {
        ErrorResponseDto response = new ErrorResponseDto();
        response.setMessage(ex.getMessage());
        response.setPath(request.getRequestURI());
        response.setTimestamp(LocalDateTime.now());
        response.setStatus(400);
        response.setError("Bad request");
        return ResponseEntity.status(400).body(response);
    }


}
