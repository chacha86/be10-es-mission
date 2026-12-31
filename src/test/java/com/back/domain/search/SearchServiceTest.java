package com.back.domain.search;

import com.back.domain.product.service.ProductService;
import com.back.domain.search.document.SearchProduct;
import com.back.domain.search.service.SearchService;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;
import org.junit.jupiter.params.provider.ValueSource;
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

    @ParameterizedTest
    @ValueSource(strings = {"맥북", "MacBook", "맥북프로", "MacBook Pro"})
    @DisplayName("맥북을 한글과 영문 중 어느 쪽으로 검색해도 같은 두 상품을 찾는다")
    void search_matchesMacBookSynonyms(String keyword) {
        // given
        var pageable = PageRequest.of(0, 10);

        // when
        var results = searchService.search(keyword, null, pageable);

        // then
        assertThat(results.getContent()).extracting(SearchProduct::getName)
                .containsExactlyInAnyOrder("Apple MacBook Pro", "맥북프로 케이스");
    }

    @ParameterizedTest
    @ValueSource(strings = {"핸드폰", "스마트폰", "휴대폰"})
    @DisplayName("핸드폰 동의어로 검색하면 세 가지 표기의 상품을 모두 찾는다")
    void search_matchesPhoneSynonyms(String keyword) {
        // given
        var pageable = PageRequest.of(0, 10);

        // when
        var results = searchService.search(keyword, null, pageable);

        // then
        assertThat(results.getContent()).extracting(SearchProduct::getName)
                .containsExactlyInAnyOrder("핸드폰 거치대", "스마트폰 충전기", "휴대폰 케이스");
    }

    @Test
    @DisplayName("자동완성은 상품명에 포함된 단어의 앞부분이 일치하는 후보만 반환한다")
    void autoComplete_matchesWordPrefixes() {
        // given
        String keyword = "노트";

        // when
        var suggestions = searchService.autoComplete(keyword);

        // then
        assertThat(suggestions).containsExactlyInAnyOrder("노트북파우치", "노트 북커버", "삼성 노트북 펜");
    }

    @ParameterizedTest
    @CsvSource({"삼성 노, 삼성 노트북 펜", "아이, 아이폰15 프로"})
    @DisplayName("자동완성은 입력한 각 단어의 앞글자가 모두 일치해야 한다")
    void autoComplete_matchesAllTypedPrefixes(String keyword, String expectedName) {
        // given: 검색어와 기대 상품명은 CsvSource에서 제공한다.

        // when
        var suggestions = searchService.autoComplete(keyword);

        // then
        assertThat(suggestions).containsExactly(expectedName);
    }

    @Test
    @DisplayName("갤럭시노트를 등록하면 갤노트 약칭과 띄어 쓴 검색어로도 찾는다")
    void search_matchesGalaxyNoteAliases() {
        // given
        var product = productService.create("갤럭시노트", "전자기기", "새 상품", 1000000);
        var pageable = PageRequest.of(0, 10);

        for (String keyword : new String[]{"갤럭시노트", "갤럭시 노트", "갤노트", "갤 노트"}) {
            // when
            var results = searchService.search(keyword, null, pageable);

            // then
            assertThat(results.getContent()).as("검색어 %s", keyword)
                    .extracting(SearchProduct::getId)
                    .containsExactly(product.getId().toString());
        }
    }
}
