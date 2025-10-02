package com.inditex.productsimilarity.domain.ports.in;


import com.inditex.productsimilarity.domain.model.ProductDetail;

import java.util.List;

public interface GetProductDetailUseCase {
    List<ProductDetail> getProductDetails(String productId);
}
