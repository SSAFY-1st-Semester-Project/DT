package com.ssafy.backend.domain.attraction.controller.dto.response;

import com.ssafy.backend.domain.attraction.controller.dto.item.AttractionSearchItem;
import com.ssafy.backend.domain.attraction.service.dto.response.AttractionSliceResult;

import java.util.List;

public record AttractionSearchPageResponse(
        List<AttractionSearchItem> data,
        PageMeta meta
) {
    public record PageMeta(
            int totalCount,
            boolean hasNext,
            Integer lastCursorId,
            String lastName,
            Integer lastBookmarkCount
    ) {}

    public static AttractionSearchPageResponse of(
            AttractionSliceResult result,
            AttractionSearchItem lastItem
    ) {
        Integer lastCursorId = null;
        String lastName = null;
        Integer lastBookmarkCount = null;

        if (lastItem != null) {
            lastCursorId = lastItem.attractionId().intValue();
            lastName = lastItem.name();
            lastBookmarkCount = lastItem.bookmarkCount();
        }

        PageMeta meta = new PageMeta(
                result.totalCount(),
                result.hasNext(),
                lastCursorId,
                lastName,
                lastBookmarkCount
        );

        return new AttractionSearchPageResponse(result.data(), meta);
    }
}