package com.ssafy.backend.domain.attraction.controller.dto.response;

public record AttractionPopularResponse(
        Long attractionId,
        String attractionName,
        String photo,
        String address,
        int bookmarkCount
) {

}
