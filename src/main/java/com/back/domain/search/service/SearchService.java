package com.back.domain.search.service;

import com.back.domain.product.repository.ProductRepository;
import com.back.domain.search.document.SearchProduct;
import com.back.domain.search.repository.SearchProductRepository;
import com.back.domain.search.service.request.SearchProductCondition;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.elasticsearch.core.ElasticsearchOperations;
import org.springframework.data.elasticsearch.core.IndexOperations;
import org.springframework.stereotype.Service;

import java.util.List;

@Slf4j
@Service
@RequiredArgsConstructor
public class SearchService {

    private final ProductRepository productRepository;
    private final SearchProductRepository searchProductRepository;
    private final ElasticsearchOperations elasticsearchOperations;

    // 재색인
    public void syncAll() {
        IndexOperations indexOps = elasticsearchOperations.indexOps(SearchProduct.class);
        indexOps.delete();
        indexOps.createWithMapping();

        List<SearchProduct> products = productRepository.findAll()
                .stream()
                .map(SearchProduct::from)
                .toList();
        searchProductRepository.saveAll(products);

        log.debug("검색용 상품 {}건 저장", products.size());
    }

    public Page<SearchProduct> search(SearchProductCondition condition, Pageable pageable) {
        if (condition.isAllCategory())
            return searchProductByName(condition, pageable);

        return searchProductByNameAndCategory(condition, pageable);
    }

    private Page<SearchProduct> searchProductByName(SearchProductCondition condition, Pageable pageable) {
        return searchProductRepository.findByName(condition.keyword(), pageable);
    }

    private Page<SearchProduct> searchProductByNameAndCategory(SearchProductCondition condition, Pageable pageable) {
        return searchProductRepository.findByNameAndCategory(condition.keyword(), condition.category(), pageable);
    }
}
