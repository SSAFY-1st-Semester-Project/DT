package com.ssafy.backend.domain.bookmark.controller.dto.response;

import com.ssafy.backend.domain.bookmark.service.dto.response.BookmarkedAttractionInfo;

public record BookmarkedAttractionResponse(
        Long attractionId,
        String attractionName,
        String photo,
        String address,
        long bookmarkCount
) {
    public static BookmarkedAttractionResponse of(BookmarkedAttractionInfo info) {
        return new BookmarkedAttractionResponse(
                info.attractionId(),
                info.attractionName(),
                info.photo(),
                info.address(),
                info.bookmarkCount()
        );
    }
}
