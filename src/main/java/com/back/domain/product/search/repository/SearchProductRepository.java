package com.back.domain.product.search.repository;

import com.back.domain.product.search.document.SearchProduct;
import org.springframework.data.elasticsearch.repository.ElasticsearchRepository;

public interface SearchProductRepository extends ElasticsearchRepository<SearchProduct, String> {
}
