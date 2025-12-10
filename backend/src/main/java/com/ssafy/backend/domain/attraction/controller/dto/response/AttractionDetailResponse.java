package com.ssafy.backend.domain.attraction.controller.dto.response;

import com.ssafy.backend.domain.attraction.service.dto.response.AttractionDetail;

import java.math.BigDecimal;

public record AttractionDetailResponse(
        Long memberId,
        Long attractionId,
        Long contentTypeId,
        Long emotionTypeId,
        String attractionName,
        String memberName,
        String photo,
        String overview,
        String address,
        BigDecimal latitude,
        BigDecimal longitude,
        boolean isBookmarked,
        int bookmarkCount
) {
    public static AttractionDetailResponse from(AttractionDetail detail, boolean isBookmarked, int bookmarkCount) {
        return new AttractionDetailResponse(
                detail.memberId(),
                detail.attractionId(),
                detail.contentTypeId(),
                detail.emotionTypeId(),
                detail.attractionName(),
                detail.memberName(),
                detail.photo(),
                detail.overview(),
                detail.address(),
                detail.latitude(),
                detail.longitude(),
                isBookmarked,
                bookmarkCount
        );
    }
}