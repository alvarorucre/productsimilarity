package com.productsimilarity.productsimilarity.integration;

import com.inditex.ProductsimilarityApplication;
import com.inditex.productsimilarity.domain.model.ProductDetail;
import com.inditex.productsimilarity.domain.ports.out.ProductDetailsRepository;
import com.inditex.productsimilarity.infrastructure.in.web.controller.impl.ProductControllerImpl;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;

import org.springframework.boot.test.mock.mockito.SpyBean;
import org.springframework.http.MediaType;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;

import java.util.List;

import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@SpringBootTest(webEnvironment = SpringBootTest.WebEnvironment.RANDOM_PORT,classes = ProductsimilarityApplication.class)
@AutoConfigureMockMvc
class ProductControllerIntegrationTests {

    @Autowired
    private MockMvc mockMvc;

    @MockitoBean
    private ProductDetailsRepository productDetailsRepository;

    @Test
    void whenValidProductId_thenReturnsProductDetails() throws Exception {
        String productId = "1";

        when(productDetailsRepository.getSimilarProducts(productId))
                .thenReturn(List.of("2", "3"));
        when(productDetailsRepository.getProduct("2"))
                .thenReturn(new ProductDetail("2", "Product 2", 10.0, true));
        when(productDetailsRepository.getProduct("3"))
                .thenReturn(new ProductDetail("3", "Product 3", 20.0, false));

        mockMvc.perform(get("/product/1/similar")
                        .contentType(MediaType.APPLICATION_JSON))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.length()").value(2))
                .andExpect(jsonPath("$[0].id").value("2"))
                .andExpect(jsonPath("$[1].id").value("3"));
    }
}
