package com.back.domain.product.service;

import com.back.domain.product.entity.Product;
import com.back.domain.product.repository.ProductRepository;

import com.back.domain.search.repository.SearchProductRepository;

import com.back.share.product.event.ProductCreatedEvent;
import lombok.RequiredArgsConstructor;
import org.springframework.context.ApplicationEventPublisher;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
public class ProductService {
    private final ProductRepository productRepository;
    private final ApplicationEventPublisher applicationEventPublisher;
    private final SearchProductRepository searchProductRepository;

    public long count() {
        return productRepository.count();
    }

    public List<Product> findAll() {
        return productRepository.findAll();
    }

    public List<Product> search(String keyword){
        return productRepository.findByNameContaining(keyword);
    }

    @Transactional
    public Product create(String name, String category, String description, int price) {
        Product product = productRepository.save(new Product(name, category, description, price));

        applicationEventPublisher.publishEvent(new ProductCreatedEvent(product.toDto()));
        return product;
    }


}
