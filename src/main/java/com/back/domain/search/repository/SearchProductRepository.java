package com.back.domain.search.repository;

import com.back.domain.search.document.SearchProduct;
import org.springframework.data.domain.Page;
import org.springframework.data.elasticsearch.annotations.Query;
import org.springframework.data.elasticsearch.repository.ElasticsearchRepository;
import org.springframework.data.domain.Pageable;

public interface SearchProductRepository extends ElasticsearchRepository<SearchProduct, String> {
    Page<SearchProduct> findByName(String keyword, Pageable pageable);
    Page<SearchProduct> findByNameAndCategory(String keyword, String category, Pageable pageable);

    Page<SearchProduct> findByAutoName(String keyword, Pageable pageable);

    @Query("""
            {
              "match": {
                "name": {
                  "query": "?0",
                  "fuzziness": "AUTO"
                }
              }
            }
            """)
    //fuzzinesss 최대 이 숫자만큼의 문자 편집을 허용
    Page<SearchProduct> findByNameFuzzy(String keyword, Pageable pageable);

}
