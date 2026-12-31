package com.back.domain.product.search.listener;

import com.back.domain.product.product.event.ProductCreatedEvent;
import com.back.domain.product.search.service.SearchService;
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
}
