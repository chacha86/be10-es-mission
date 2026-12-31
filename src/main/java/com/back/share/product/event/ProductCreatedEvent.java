package com.back.share.product.event;

import com.back.share.product.dto.ProductDto;
import lombok.AllArgsConstructor;
import lombok.Getter;

@Getter
@AllArgsConstructor
public class ProductCreatedEvent {
    private final ProductDto productDto;
}
