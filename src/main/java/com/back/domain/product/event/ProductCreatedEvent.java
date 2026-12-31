package com.back.domain.product.event;

public record ProductCreatedEvent(
    String id,
    String name,
    String description,
    String category
) {
}
