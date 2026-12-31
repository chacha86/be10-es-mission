package com.back.domain.search.listener;

import com.back.domain.product.event.ProductCreatedEvent;
import com.back.domain.search.service.SearchService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.event.TransactionalEventListener;

@Service
@RequiredArgsConstructor
public class SearchEventListener {

    private final SearchService searchService;

    // DB 저장이 확정된 뒤에 실행된다
    @TransactionalEventListener
    public void handle(ProductCreatedEvent event){
        searchService.save(event.product());
    }
}
