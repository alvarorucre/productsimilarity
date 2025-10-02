package com.inditex.productsimilarity.infrastructure.in.web.controller;

import com.inditex.productsimilarity.infrastructure.in.DTO.ProductDetailDTO;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import org.springframework.context.annotation.Description;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

/*
 * ProductController
 * This interface defines the methods for the ProductControllerImpl class.
 */
@RestController
@RequestMapping("/product")
public interface ProductController {

    @GetMapping("/{productId}/similar")
    @Operation(summary = "Get similar products by product ID")
    @Description("Get similar products by product ID")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Successfully retrieved similar products"),
            @ApiResponse(responseCode = "400", description = "Invalid request"),
            @ApiResponse(responseCode = "500", description = "Internal server error")
    })
    public ResponseEntity<List<ProductDetailDTO>> getSimilarProductsById(@PathVariable("productId") String productId);
}
