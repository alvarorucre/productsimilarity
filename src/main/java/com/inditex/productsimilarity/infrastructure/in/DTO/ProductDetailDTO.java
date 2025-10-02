package com.inditex.productsimilarity.infrastructure.in.DTO;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;


/*
 * ProductDetailDto
 * This class represents the DTO for the ProductDetail entity.
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class ProductDetailDTO {
    private String id;
    private String name;
    private Double price;
    private Boolean availability;
}