package com.back.domain.product.service;

import com.back.domain.product.entity.Product;
import com.back.domain.product.event.ProductCreatedEvent;
import com.back.domain.product.repository.ProductRepository;
import jakarta.validation.constraints.NotBlank;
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

    @Transactional
    public Product create(String name, String category, String description, int price) {
        Product product = productRepository.save(new Product(name, category, description, price));
        eventPublisher.publishEvent(new ProductCreatedEvent(product));

        return product;
    }

  public List<Product> search(@NotBlank String keyword) {
    return productRepository.findByNameContaining(keyword);
  }
}
