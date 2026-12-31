package com.back.domain.product.search;

import com.back.domain.product.product.service.ProductService;
import com.back.domain.product.search.service.SearchService;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.data.domain.PageRequest;

import static org.assertj.core.api.Assertions.assertThat;

@SpringBootTest
public class SearchServiceTest {
    @Autowired
    private SearchService searchService;
    @Autowired
    private ProductService productService;

    @Test
    @DisplayName("nori로 쪼개면 붙여 쓴 상품도 찾는다")
    void t1() {
        assertThat(count("노트북")).isEqualTo(5);
        assertThat(count("삼성 노트북")).isEqualTo(2);
    }

    @Test
    @DisplayName("카테고리로 거르면 진짜 노트북만 남는다")
    void t2() {
        assertThat(searchService.search("노트북", "전자기기", PageRequest.of(0,10))
                .getTotalElements()).isEqualTo(3);
        assertThat(searchService.search("노트북", "전자", PageRequest.of(0,10))
                .getTotalElements()).isEqualTo(0);
    }

    private long count(String keyword) {
        return searchService.search(keyword, null, PageRequest.of(0, 10)).getTotalElements();
    }

    @Test
    @DisplayName("새로 등록한 상품도 검색된다")
    void t3() {
        productService.create("갤럭시워치", "전자기기", "새 상품", 300000);

        assertThat(count("갤럭시")).isEqualTo(1);
    }
}
