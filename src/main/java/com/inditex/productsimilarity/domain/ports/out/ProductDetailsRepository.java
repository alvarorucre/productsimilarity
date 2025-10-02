package com.inditex.productsimilarity.domain.ports.out;

import com.inditex.productsimilarity.domain.model.ProductDetail;

import java.util.List;

public interface ProductDetailsRepository {
    ProductDetail getProduct(String productId);
    List<String> getSimilarProducts(String productId);
}
