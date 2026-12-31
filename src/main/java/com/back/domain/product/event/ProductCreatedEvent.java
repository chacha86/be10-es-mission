package com.back.domain.product.event;

import com.back.domain.product.entity.Product;
import lombok.Getter;


public record ProductCreatedEvent(Product product) {
}
