package com.back.global.initData;

import com.back.domain.product.service.ProductService;
import com.back.domain.search.service.SearchService;
import lombok.RequiredArgsConstructor;
import org.springframework.boot.ApplicationRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
@RequiredArgsConstructor
public class BaseInitData {
    private final ProductService productService;
    private final SearchService searchService;

    @Bean
    public ApplicationRunner baseInitDataRunner() {
        return args -> {
            work1();
            searchService.syncAll();
        };
    }

    // 상품 35개 넣기
    private void work1() {
        if (productService.count() > 0) return;

        productService.create("삼성전자노트북", "전자기기", "삼성에서 만든 고성능 노트북입니다", 1500000);
        productService.create("삼성 노트북 펜", "전자기기", "펜 기능이 있는 노트북", 1800000);
        productService.create("LG그램노트북", "전자기기", "LG전자의 초경량 노트북", 1600000);
        productService.create("노트북파우치", "액세서리", "노트북 보관용 파우치", 35000);
        productService.create("노트 북커버", "문구", "다이어리 노트 커버", 15000);
        productService.create("Apple MacBook Pro", "전자기기", "애플 맥북 프로 16인치", 3500000);
        productService.create("맥북프로 케이스", "액세서리", "MacBook 전용 케이스", 45000);
        productService.create("에어팟 프로", "전자기기", "AirPods Pro 2세대", 359000);
        productService.create("AirPods Max", "전자기기", "애플 에어팟 맥스 헤드폰", 769000);
        productService.create("아이폰15 프로", "전자기기", "iPhone 15 Pro 256GB", 1550000);
        productService.create("무선 이어폰", "전자기기", "블루투스 이어폰 최신형", 89000);
        productService.create("블루투스 헤드셋", "전자기기", "무선 헤드폰 게이밍용", 120000);
        productService.create("유선 이어폰", "전자기기", "고음질 유선 이어폰", 45000);
        productService.create("게이밍 헤드폰", "전자기기", "게임용 무선 헤드셋", 150000);
        productService.create("휴대폰 케이스", "액세서리", "스마트폰 보호 케이스", 25000);
        productService.create("핸드폰 거치대", "액세서리", "휴대폰 차량용 거치대", 18000);
        productService.create("스마트폰 충전기", "액세서리", "고속 휴대폰 충전기", 22000);
        productService.create("키보드 기계식", "전자기기", "청축 기계식 키보드", 89000);
        productService.create("무선 키보드", "전자기기", "블루투스 키보드 슬림형", 55000);
        productService.create("모니터 27인치", "전자기기", "삼성 27인치 모니터", 350000);
        productService.create("모니터 암", "액세서리", "모니터 거치대 암", 45000);
        productService.create("마우스 무선", "전자기기", "로지텍 무선 마우스", 35000);
        productService.create("마우스 패드", "액세서리", "게이밍 마우스패드 대형", 25000);
        productService.create("운동화 나이키", "신발", "나이키 에어맥스 운동화", 159000);
        productService.create("나이키 반팔티", "의류", "Nike 드라이핏 반팔", 45000);
        productService.create("아디다스 운동화", "신발", "아디다스 울트라부스트", 189000);
        productService.create("런닝화 아식스", "신발", "아식스 젤카야노 런닝화", 169000);
        productService.create("여름 반바지", "의류", "시원한 면 소재로 제작된 캐주얼 반바지", 35000);
        productService.create("린넨 셔츠", "의류", "여름에 입기 좋은 시원한 린넨 소재", 55000);
        productService.create("가디건", "의류", "봄가을에 입기 좋은 얇은 니트", 45000);
        productService.create("패딩 점퍼", "의류", "겨울철 따뜻한 오리털 패딩", 250000);
        productService.create("C타입 충전기", "액세서리", "USB-C 고속충전기", 15000);
        productService.create("USB 허브", "액세서리", "USB 3.0 4포트 허브", 25000);
        productService.create("HDMI 케이블", "액세서리", "4K HDMI 2.1 케이블", 18000);
        productService.create("65W 충전어댑터", "액세서리", "PD 65W 고속 충전기", 35000);
        productService.create("게이밍 노트북 가방", "액세서리", "가방", 50000);
        productService.create("게이밍노트북가방", "액세서리", "가방", 50000);
    }
}
