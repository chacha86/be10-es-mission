package com.back.domain.search;

import com.back.domain.search.service.SearchService;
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

    @Test
    @DisplayName("nori로 쪼개면 붙여 쓴 상품도 찾는다")
    void t1() {
        assertThat(count("노트북")).isEqualTo(5);
        assertThat(count("삼성 노트북")).isEqualTo(2);
    }

    private long count(String keyword) {
        return searchService.search(keyword, PageRequest.of(0, 10)).getTotalElements();
    }
}
