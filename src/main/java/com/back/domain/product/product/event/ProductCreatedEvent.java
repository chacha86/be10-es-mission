package com.back.domain.product.product.event;

import com.back.domain.product.product.entity.Product;

public record ProductCreatedEvent(Product product) {
}
