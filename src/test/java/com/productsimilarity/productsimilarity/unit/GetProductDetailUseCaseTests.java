package com.productsimilarity.productsimilarity.unit;

import com.inditex.productsimilarity.application.GetProductDetailUseCaseImpl;
import com.inditex.productsimilarity.domain.model.ProductDetail;
import com.inditex.productsimilarity.domain.ports.in.GetProductDetailUseCase;
import com.inditex.productsimilarity.domain.ports.out.ProductDetailsRepository;
import feign.FeignException;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.Mockito.*;

public class GetProductDetailUseCaseTests {

    private ProductDetailsRepository productDetailsRepository;
    private GetProductDetailUseCase getProductDetailUseCase;

    @BeforeEach
    void setUp() {
        productDetailsRepository = mock(ProductDetailsRepository.class);
        getProductDetailUseCase = new GetProductDetailUseCaseImpl(productDetailsRepository);
    }

    @Test
    void shouldReturnProductDetailsForSimilarProducts() {
        String productId = "1";
        List<String> similarIds = List.of("2", "3");
        ProductDetail product2 = new ProductDetail("2", "name2", 10.0, true);
        ProductDetail product3 = new ProductDetail("3", "name3", 20.0, false);

        when(productDetailsRepository.getSimilarProducts(productId)).thenReturn(similarIds);
        when(productDetailsRepository.getProduct("2")).thenReturn(product2);
        when(productDetailsRepository.getProduct("3")).thenReturn(product3);

        List<ProductDetail> result = getProductDetailUseCase.getProductDetails(productId);

        assertEquals(2, result.size());
        assertEquals(product2, result.get(0));
        assertEquals(product3, result.get(1));

        verify(productDetailsRepository).getSimilarProducts(productId);
        verify(productDetailsRepository).getProduct("2");
        verify(productDetailsRepository).getProduct("3");
        verifyNoMoreInteractions(productDetailsRepository);
    }

    @Test
    void shouldReturnEmptyListWhenNoSimilarProducts() {
        String productId = "1";
        when(productDetailsRepository.getSimilarProducts(productId)).thenReturn(List.of());

        List<ProductDetail> result = getProductDetailUseCase.getProductDetails(productId);

        assertEquals(0, result.size());
        verify(productDetailsRepository).getSimilarProducts(productId);
        verifyNoMoreInteractions(productDetailsRepository);
    }

    @Test
    void whenFeignExceptionOccursThrowsRuntimeException() {
        String productId = "1";

        FeignException feignException = Mockito.mock(FeignException.class);
        when(productDetailsRepository.getSimilarProducts(productId)).thenThrow(feignException);

        RuntimeException thrown = assertThrows(RuntimeException.class, () ->
                getProductDetailUseCase.getProductDetails(productId));

        assert(thrown.getCause() instanceof FeignException);

        verify(productDetailsRepository).getSimilarProducts(productId);
        verifyNoMoreInteractions(productDetailsRepository);
    }
}
