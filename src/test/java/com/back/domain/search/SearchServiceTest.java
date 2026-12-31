package com.back.domain.search;

import com.back.domain.search.document.SearchProduct;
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
    @DisplayName("기본 분석기는 노트북이 독립된 단어로 들어간 상품만 찾는다")
    void search_matchesOnlyStandaloneNotebookToken() {
        // given
        var pageable = PageRequest.of(0, 10);

        // when
        var results = searchService.search("노트북", pageable);

        // then
        assertThat(results.getTotalElements()).isEqualTo(1);
        assertThat(results.getContent()).extracting(SearchProduct::getName)
                .containsExactly("삼성 노트북 펜");
    }
}
