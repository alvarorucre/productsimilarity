package com.inditex.productsimilarity.infrastructure.in.web.controller.impl;

import com.inditex.productsimilarity.domain.model.ProductDetail;
import com.inditex.productsimilarity.domain.ports.in.GetProductDetailUseCase;
import com.inditex.productsimilarity.infrastructure.in.DTO.ProductDetailDTO;
import com.inditex.productsimilarity.infrastructure.in.web.controller.ProductController;
import lombok.AllArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

/*
 * ProductControllerImpl
 * This class implements the ProductController interface and provides the implementation for the methods defined in the interface.
 */
@RestController
@AllArgsConstructor
public class ProductControllerImpl implements ProductController {

    private final GetProductDetailUseCase getProductDetailUseCase;

    @Override
    public ResponseEntity<List<ProductDetailDTO>> getSimilarProductsById(String productId) {
        if(productId == null || productId.isEmpty()) {
            throw new IllegalArgumentException("Product ID must not be null or empty.");
        }
        List<ProductDetail> productDetails = getProductDetailUseCase.getProductDetails(productId);
        List<ProductDetailDTO> productDetailDTOS = productDetails.stream()
                .distinct()
                .map(e -> ProductDetailDTO.builder()
                .id(e.getId())
                .name(e.getName())
                .price(e.getPrice())
                .availability(e.isAvailability())
                .build()).toList();
        return new ResponseEntity<>(productDetailDTOS, HttpStatus.OK);
    }
}
