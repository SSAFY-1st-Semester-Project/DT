package com.ssafy.backend.domain.bookmark.service.dto.response;

public record BookmarkedAttractionInfo(
    Long attractionId,
    String attractionName,
    String photo,
    String address,
    long bookmarkCount
) { }