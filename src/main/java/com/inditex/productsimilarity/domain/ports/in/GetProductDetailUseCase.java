package com.inditex.productsimilarity.domain.ports.in;


import com.inditex.productsimilarity.domain.model.ProductDetail;

import java.util.List;

/*
 * GetProductDetailUseCase
 * This interface defines the methods for the GetProductDetailUseCaseImpl class.
 * It is one of the inbound ports of the application.
 * */
public interface GetProductDetailUseCase {
    List<ProductDetail> getProductDetails(String productId);
}
