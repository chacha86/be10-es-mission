package com.back.domain.search;

import com.back.domain.product.service.ProductService;
import com.back.domain.search.document.SearchProduct;
import com.back.domain.search.service.SearchService;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.data.domain.PageRequest;

import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;

@SpringBootTest
class SearchServiceTest {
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
        assertThat(searchService.search("노트북", "전자기기", PageRequest.of(0, 10)).getTotalElements()).isEqualTo(3);
        assertThat(searchService.search("노트북", "전자", PageRequest.of(0, 10)).getTotalElements()).isEqualTo(0);
    }

    @Test
    @DisplayName("새로 등록한 상품도 검색된다")
    void t3() {
        productService.create("갤럭시워치", "전자기기", "새 상품", 300000);

        assertThat(count("갤럭시")).isEqualTo(1);
    }

    @Test
    @DisplayName("동의어로 등록한 말로도 찾는다")
    void t4() {
        assertThat(count("맥북")).isEqualTo(2);
        assertThat(count("핸드폰")).isEqualTo(3);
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

    @Test
    @DisplayName("이어폰, 무선 이어폰으로 찾으면 에어팟도 나오고, 유선 이어폰으로 찾으면 안 나온다")
    void t7() {
        assertThat(names("이어폰")).containsExactlyInAnyOrder("무선 이어폰", "유선 이어폰", "에어팟 프로", "AirPods Max");
        assertThat(names("무선 이어폰")).containsExactlyInAnyOrder("무선 이어폰", "에어팟 프로", "AirPods Max");
        assertThat(names("유선 이어폰")).containsExactly("유선 이어폰");
    }

    private List<String> names(String keyword) {
        return searchService.search(keyword, null, PageRequest.of(0, 10)).map(SearchProduct::getName).getContent();
    }

    private long count(String keyword) {
        return searchService.search(keyword, null, PageRequest.of(0, 10)).getTotalElements();
    }
}