package com.back.share.product.dto;

import lombok.AllArgsConstructor;
import lombok.Getter;

@Getter
@AllArgsConstructor
public class ProductDto {
    private final Long id;
    private final String name;
    private final String category;
    private final String description;
    private final int price;
}
