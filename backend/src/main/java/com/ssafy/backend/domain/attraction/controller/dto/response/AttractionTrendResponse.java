package com.ssafy.backend.domain.attraction.controller.dto.response;

import com.ssafy.backend.domain.attraction.service.dto.response.AttractionTrendInfo;

public record AttractionTrendResponse(
        Long attractionId,
        String attractionName,
        String photo,
        String address,
        long bookmarkCount
) {
    public static AttractionTrendResponse of(AttractionTrendInfo info) {
        return new AttractionTrendResponse(
                info.attractionId(),
                info.attractionName(),
                info.photo(),
                info.address(),
                info.bookmarkCount()
        );
    }
}
