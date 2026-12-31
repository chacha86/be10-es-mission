package com.back.domain.search.listener;

import com.back.domain.product.event.ProductCreatedEvent;
import com.back.domain.product.event.ProductDeletedEvent;
import com.back.domain.product.event.ProductUpdatedEvent;
import com.back.domain.search.service.SearchService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;
import org.springframework.transaction.event.TransactionalEventListener;

@Component
@RequiredArgsConstructor
public class SearchEventListener {

    private final SearchService searchService;

    @TransactionalEventListener
    public void handle(ProductCreatedEvent event) {
        searchService.save(event.product());
    }

    @TransactionalEventListener
    public void handle(ProductUpdatedEvent event) {
        searchService.save(event.product());
    }

    @TransactionalEventListener
    public void handle(ProductDeletedEvent event) {
        searchService.delete(event.productId());
    }
}
