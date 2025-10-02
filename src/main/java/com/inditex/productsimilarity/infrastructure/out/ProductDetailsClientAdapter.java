package com.inditex.productsimilarity.infrastructure.out;

import com.inditex.productsimilarity.domain.model.ProductDetail;
import com.inditex.productsimilarity.domain.ports.out.ProductDetailsRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
@RequiredArgsConstructor
public class ProductDetailsClientAdapter implements ProductDetailsRepository {

    private final ProductDetailsFacade productDetailsFacade;

    @Override
    public ProductDetail getProduct(String productId) {
        return productDetailsFacade.getProduct(productId);
    }

    @Override
    public List<String> getSimilarProducts(String productId) {
        return productDetailsFacade.getSimilarProducts(productId);
    }

}
