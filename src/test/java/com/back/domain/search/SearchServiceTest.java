package com.back.domain.search;

import com.back.domain.search.document.SearchProduct;
import com.back.domain.search.service.SearchService;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.data.domain.PageRequest;

import static org.assertj.core.api.Assertions.assertThat;

@SpringBootTest
class SearchServiceTest {
    @Autowired
    private SearchService searchService;

    @ParameterizedTest
    @CsvSource(
            nullValues = "null",
            value = {
                "노트북, null, 5",
                "삼성 노트북, null, 2",
                "삼성, null, 2"
            })
    @DisplayName("Nori 분석기로 붙여 쓴 상품명과 띄어 쓴 상품명을 모두 찾는다")
    void search_matchesCompoundAndSpacedNames(String keyword, String category, long expectedCount) {
        // given
        var pageable = PageRequest.of(0, 10);

        // when
        var results = searchService.search(keyword, category, pageable);

        // then
        assertThat(results.getTotalElements()).isEqualTo(expectedCount);
        assertThat(results.getContent()).extracting(SearchProduct::getName)
                .contains("삼성전자노트북", "삼성 노트북 펜");
    }
}
