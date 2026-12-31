package com.back.domain.search.in;

import com.back.domain.search.service.SearchService;
import com.back.share.product.event.ProductCreatedEvent;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;
import org.springframework.transaction.event.TransactionalEventListener;

@Component
@RequiredArgsConstructor
public class SearchEventListener {

    private final SearchService searchService;

    @TransactionalEventListener
    public void handle(ProductCreatedEvent event){
        searchService.save(event.getProductDto());
    }
}
