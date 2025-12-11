package com.ssafy.backend.domain.bookmark.controller.dto.response;

public record BookmarkCheckResponse(
        boolean isBookmarked
) {
    public static BookmarkCheckResponse of(boolean isBookmarked) {
        return new BookmarkCheckResponse(isBookmarked);
    }
}
