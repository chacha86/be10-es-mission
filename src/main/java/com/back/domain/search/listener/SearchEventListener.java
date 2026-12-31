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

	// DB 저장이 확정된 뒤 실행
	// AfterCommit이 기본 값
	@TransactionalEventListener
	public void handle(ProductCreatedEvent event) {
		searchService.save(event.product());
	}
}
