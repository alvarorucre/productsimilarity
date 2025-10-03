package com.inditex.productsimilarity.domain.model;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;

/*
 * ProductDetail
 * This class represents the domain model for the ProductDetail entity.
 */
@Builder
@Data
@AllArgsConstructor
public class ProductDetail {
    private String id;
    private String name;
    private double price;
    private boolean availability;
}
