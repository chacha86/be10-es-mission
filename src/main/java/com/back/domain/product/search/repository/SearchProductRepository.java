package com.back.domain.product.search.repository;

import com.back.domain.product.search.document.SearchProduct;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.elasticsearch.repository.ElasticsearchRepository;

public interface SearchProductRepository extends ElasticsearchRepository<SearchProduct, String> {
    Page<SearchProduct> findByName(String keyword, Pageable pageable);

    Page<SearchProduct> findByNameAndCategory(String keyword, String category, Pageable pageable);
}
