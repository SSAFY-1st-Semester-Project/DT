package com.ssafy.backend.domain.attraction.controller.dto.item;

import java.math.BigDecimal;

public record AttractionSearchItem(
        Long attractionId,
        Long contentTypeId,
        Long emotionTypeId,
        String name,
        String photo,
        String address,
        BigDecimal latitude,
        BigDecimal longitude,
        Boolean isBookmarked,
        Integer bookmarkCount,
        Integer diaryCount
) {}
