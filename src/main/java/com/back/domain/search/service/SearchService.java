package com.back.domain.search.service;

import com.back.domain.product.entity.Product;
import com.back.domain.product.repository.ProductRepository;
import com.back.domain.search.document.SearchProduct;
import com.back.domain.search.repository.SearchProductRepository;
import jakarta.validation.constraints.NotBlank;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.elasticsearch.core.ElasticsearchOperations;
import org.springframework.data.elasticsearch.core.IndexOperations;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;

import java.text.Normalizer;
import java.util.List;

@Service
@RequiredArgsConstructor
@Slf4j
public class SearchService {
    private final ProductRepository productRepository;
    private final SearchProductRepository searchProductRepository;
    private final ElasticsearchOperations elasticsearchOperations;

    public void syncAll() {
        IndexOperations indexOps = elasticsearchOperations.indexOps(SearchProduct.class); //인덱스 설정과 관련된 Spring의 인터페이스

        // 비우기
        indexOps.delete();
        indexOps.createWithMapping();

        //상품 가져오기
        List<SearchProduct> products = productRepository.findAll()
                .stream()
                .map(SearchProduct::from) //Product -> SearchProduct로 바꾸는 메소드  사용
                .toList();

        //한꺼번에 가져오고
        searchProductRepository.saveAll(products);

        log.debug("검색용 상품 {}건 저장", products.size());
    }

    public Page<SearchProduct> search(@NotBlank String keyword, String category, Pageable pageable) {
        Page<SearchProduct> result;

        if(category == null){
            result = searchProductRepository.findByName(keyword, pageable);
            if(result.getTotalElements() == 0) result = searchProductRepository.findByNameFuzzy(keyword, pageable);
            if(result.getTotalElements() == 0) result = searchProductRepository.findByNormalizedNameAndFuzzy(
                    Normalizer.normalize(keyword, Normalizer.Form.NFD),
                    pageable);
        }
        else{
            result =  searchProductRepository.findByNameAndCategory(keyword, category, pageable);
            if(result.getTotalElements() == 0) result = searchProductRepository.findByNameAndCategoryFuzzy(keyword, category, pageable);
        }

        return result;
    }

    public void save(Product product) {
        searchProductRepository.save(SearchProduct.from(product));
    }

    public List<String> autoComplete(String keyword) {
        return searchProductRepository.findByAutoName(keyword, PageRequest.of(0, 5))
                .map(SearchProduct::getName)
                .getContent();
    }
}
