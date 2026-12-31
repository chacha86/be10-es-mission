package com.back.domain.product.event;

import com.back.domain.product.entity.Product;

public record ProductModifiedEvent(Product product) {
}