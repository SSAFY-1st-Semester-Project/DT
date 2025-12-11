package com.ssafy.backend.domain.attraction.service.dto.response;

public record AttractionTrendInfo(
        Long attractionId,
        String attractionName,
        String photo,
        String address,
        long bookmarkCount
) { }