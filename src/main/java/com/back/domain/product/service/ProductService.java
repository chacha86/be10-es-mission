package com.back.domain.product.service;

import com.back.domain.product.entity.Product;
import com.back.domain.product.event.ProductCreatedEvent;
import com.back.domain.product.event.ProductDeletedEvent;
import com.back.domain.product.event.ProductUpdatedEvent;
import com.back.domain.product.repository.ProductRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.context.ApplicationEventPublisher;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
public class ProductService {
    private final ProductRepository productRepository;
    private final ApplicationEventPublisher eventPublisher;

    public long count() {
        return productRepository.count();
    }

    public List<Product> findAll() {
        return productRepository.findAll();
    }

    public List<Product> search(String keyword) {
        return productRepository.findByNameContaining(keyword);
    }

    @Transactional
    public Product create(String name, String category, String description, int price) {
        Product product = productRepository.save(new Product(name, category, description, price));
        eventPublisher.publishEvent(new ProductCreatedEvent(product));
        return product;
    }

    @Transactional
    public Product update(long id, String name, String category, String description, int price) {
        Product product = productRepository.findById(id).orElseThrow();
        product.update(name, category, description, price);
        eventPublisher.publishEvent(new ProductUpdatedEvent(product));
        return product;
    }

    @Transactional
    public void delete(long id) {
        productRepository.deleteById(id);
        eventPublisher.publishEvent(new ProductDeletedEvent(id));
    }

}
