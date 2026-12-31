package com.back.domain.search.service;

import com.back.domain.product.entity.Product;
import com.back.domain.product.repository.ProductRepository;
import com.back.domain.search.document.SearchProduct;
import com.back.domain.search.repository.SearchProductRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.elasticsearch.core.ElasticsearchOperations;
import org.springframework.data.elasticsearch.core.IndexOperations;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
@Slf4j
public class SearchService {

    private final ProductRepository productRepository;
    private final SearchProductRepository searchProductRepository;
    private final ElasticsearchOperations elasticsearchOperations;

    public void save(Product product) {

        searchProductRepository.save(SearchProduct.from(product));
    }

    public List<String> autoComplete(String keyword) {

        return searchProductRepository
                .findByAutoName(keyword, PageRequest.of(0, 5))
                .map(SearchProduct::getName)
                .getContent();
    }

    public Page<SearchProduct> search(String keyword, String category, Pageable pageable) {

        if (category != null && !category.isBlank()) {
            return searchProductRepository.findByNameAndCategory(keyword, category,pageable);
        }

        Page<SearchProduct> result =
                searchProductRepository.findByName(keyword, pageable);

        if (result.getTotalElements() == 0) {
            return searchProductRepository.findByNameFuzzy(
                    keyword, pageable);
        }

        return result;

    }

    public void syncAll() {
        IndexOperations indexOps =
                elasticsearchOperations.indexOps(SearchProduct.class);

        indexOps.delete();
        indexOps.createWithMapping();

        List<SearchProduct> products = productRepository.findAll()
                .stream()
                .map(SearchProduct::from)
                .toList();

        searchProductRepository.saveAll(products);

        log.debug("검색용 상품 {}건 저장", products.size());
    }
}