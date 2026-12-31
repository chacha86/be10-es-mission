package com.back.domain.product.product;

import com.back.domain.product.product.service.ProductService;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import static org.assertj.core.api.Assertions.assertThat;

@SpringBootTest
class ProductServiceTest {
    @Autowired
    private ProductService productService;

    @Test
    @DisplayName("LIKE는 똑같이 이어진 글자만 찾는다")
    void t1() {
        assertThat(productService.search("노트북")).hasSize(4);
        assertThat(productService.search("삼성 노트북")).hasSize(1);
    }
}
