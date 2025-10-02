package com.inditex.productsimilarity.application;

import com.inditex.productsimilarity.domain.model.ProductDetail;
import com.inditex.productsimilarity.domain.ports.in.GetProductDetailUseCase;
import com.inditex.productsimilarity.domain.ports.out.ProductDetailsRepository;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

/*
 * GetProductDetailUseCaseImpl
 * This class implements the GetProductDetailUseCase interface and provides the implementation for the methods defined in the interface.
 */
@Service
@AllArgsConstructor
public class GetProductDetailUseCaseImpl implements GetProductDetailUseCase {

    private final ProductDetailsRepository productDetailsPort;

    @Override
    public List<ProductDetail> getProductDetails(String productId) {
        try{
            List<String> similarIds = productDetailsPort.getSimilarProducts(productId);
            return similarIds.stream().map(productDetailsPort::getProduct).toList();
        }catch(Exception e){
            throw new RuntimeException("Error retrieving product details", e);
        }

    }
}
