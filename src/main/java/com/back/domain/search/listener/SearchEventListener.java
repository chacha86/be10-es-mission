package com.back.domain.search.listener;

import com.back.domain.product.event.ProductCreatedEvent;
import com.back.domain.search.service.SearchService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;
import org.springframework.transaction.event.TransactionalEventListener;

@Component
@RequiredArgsConstructor
public class SearchEventListener {
    private final SearchService searchService;

    // DB 저장 확정 후 실행
    @TransactionalEventListener
    public void handle(ProductCreatedEvent event) {
        searchService.save(event.product());
    }
}
