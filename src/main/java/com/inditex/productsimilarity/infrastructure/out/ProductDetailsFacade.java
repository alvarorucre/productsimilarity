package com.inditex.productsimilarity.infrastructure.out;

import com.inditex.productsimilarity.domain.model.ProductDetail;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

import java.util.List;

/*
    ProductDetailsFacade
    This class represents the facade for the ProductDetailsClient API
 */
@FeignClient(name = "productDetailsClient", url = "${clients.product.url}")
public interface ProductDetailsFacade {

    @GetMapping("/product/{productId}")
    ProductDetail getProduct(@PathVariable("productId") String productId);

    @GetMapping("/product/{productId}/similarids")
    List<String> getSimilarProducts(@PathVariable("productId") String productId);

}
