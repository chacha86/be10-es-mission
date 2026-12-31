package com.back.domain.search.service;

import com.back.domain.product.entity.Product;
import com.back.domain.product.service.ProductService;
import com.back.domain.search.repository.SearchProductRepository;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.data.domain.PageRequest;

import static org.assertj.core.api.Assertions.assertThat;

@SpringBootTest
class SearchServiceTest {

    @Autowired
    private SearchService searchService;

    @Autowired
    private ProductService productService;

    @Autowired
    private SearchProductRepository searchProductRepository;

    @Test
    @DisplayName("nori로 쪼개면 붙여 쓴 상품도 찾는다")
    void t1() {
        assertThat(count("노트북")).isEqualTo(5);
        assertThat(count("삼성 노트북")).isEqualTo(2);
    }

    @Test
    @DisplayName("카테고리로 거르면 진짜 노트북만 남는다")
    void t2() {
        assertThat(searchService.search("노트북", "전자기기", PageRequest.of(0, 10)).getTotalElements()).isEqualTo(3);
        assertThat(searchService.search("노트북", "전자", PageRequest.of(0, 10)).getTotalElements()).isEqualTo(0);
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

    @Test
    @DisplayName("갤노트로 검색하면 갤럭시노트가 나온다")
    void t4() {
        Product product = productService.create("갤럭시노트", "전자기기", "새 상품", 1200000);

        try {
            assertThat(searchService.search("갤노트", null, PageRequest.of(0, 10)).getContent())
                    .extracting("name")
                    .containsExactly("갤럭시노트");
        } finally {
            // 다른 테스트의 검색 결과 수에 영향을 주지 않도록 지운다
            searchProductRepository.deleteById(String.valueOf(product.getId()));
        }
    }

    @Test
    @DisplayName("하나도 없으면 오타를 봐준다")
    void t5() {
        assertThat(count("놑트북")).isEqualTo(4);
        assertThat(count("키볻드")).isEqualTo(0);
    }

    @Test
    @DisplayName("앞글자만 쳐도 후보가 나온다")
    void t6() {
        assertThat(searchService.autoComplete("노트")).containsExactlyInAnyOrder("노트북파우치", "노트 북커버", "삼성 노트북 펜");
    }
}
