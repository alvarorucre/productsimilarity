package com.inditex.productsimilarity.domain.ports.out;

import com.inditex.productsimilarity.domain.model.ProductDetail;

import java.util.List;

/*
 * ProductDetailsRepository
 * This interface defines the methods for the ProductDetailsRepositoryImpl class.
 * It is one of the outbound ports of the application.
 */
public interface ProductDetailsRepository {
    ProductDetail getProduct(String productId);
    List<String> getSimilarProducts(String productId);
}
