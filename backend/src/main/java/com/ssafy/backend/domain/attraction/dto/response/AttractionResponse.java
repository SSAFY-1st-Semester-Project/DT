package com.ssafy.backend.domain.attraction.dto.response;

import com.ssafy.backend.domain.attraction.dto.AttractionDetail;
import java.math.BigDecimal;

public record AttractionResponse(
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
    public static AttractionResponse from(AttractionDetail detail) {
        return new AttractionResponse(
                detail.memberId(),
                detail.sidoName(),
                detail.gugunName(),
                detail.contentTypeName(),
                detail.emotionTypeName(),
                detail.memberName(),
                detail.attractionName(),
                detail.photo(),
                detail.overview(),
                detail.address(),
                detail.latitude(),
                detail.longitude(),
                detail.isBookmarked(),
                detail.bookmarkCount()
        );
    }
}