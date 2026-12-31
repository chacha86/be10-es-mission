package com.back.domain.search.controller;

import com.back.domain.search.document.SearchProduct;
import com.back.domain.search.service.SearchService;
import com.back.domain.search.service.request.SearchProductCondition;
import jakarta.validation.Valid;
import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/v1/search")
@RequiredArgsConstructor
public class SearchController {
    private final SearchService searchService;

    @GetMapping
    public Page<SearchProduct> search(
            @RequestParam(defaultValue = "0") @Min(0) int page,
            @RequestParam(defaultValue = "10") @Min(1) @Max(100) int size,
            @Valid SearchProductCondition condition
    ) {
        return searchService.search(condition, PageRequest.of(page, size));
    }

    @GetMapping("/auto")
    public List<String> autoComplete(@RequestParam @NotBlank String keyword) {
        return searchService.autoComplete(keyword);
    }
}
