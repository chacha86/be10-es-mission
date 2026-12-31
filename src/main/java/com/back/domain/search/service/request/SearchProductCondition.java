package com.back.domain.search.service.request;

import jakarta.validation.constraints.NotBlank;
import org.springframework.util.StringUtils;

public record SearchProductCondition(
        @NotBlank String keyword,
        String category
) {
    private static final String ALL_CATEGORY = "ALL";

    public SearchProductCondition {
        category = StringUtils.hasText(category) ? category : ALL_CATEGORY;
    }

    public boolean isAllCategory() {
        return ALL_CATEGORY.equals(category);
    }
}