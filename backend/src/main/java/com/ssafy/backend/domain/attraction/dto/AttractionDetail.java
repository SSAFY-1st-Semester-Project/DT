package com.ssafy.backend.domain.attraction.dto;

import lombok.Builder;
import java.math.BigDecimal;

@Builder
public record AttractionDetail(
        Long memberId,
        String sidoName,
        String gugunName,
        String contentTypeName,
        String emotionTypeName,
        String memberName,
        String attractionName,
        String photo,
        String overview,
        String address,
        BigDecimal latitude,
        BigDecimal longitude,
        boolean isBookmarked,
        int bookmarkCount
) {
}