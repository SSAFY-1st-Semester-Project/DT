package com.ssafy.backend.domain.attraction.controller.dto.cursor;

import com.ssafy.backend.domain.attraction.SortType;
import com.ssafy.backend.domain.attraction.controller.dto.item.AttractionSearchItem;
import com.ssafy.backend.global.response.SliceResponse;

public record AttractionCursor(
        Integer bookmarkCount,  // 인기순 정렬
        String name,            // 이름순 정렬
        Long id                 // 중복 방지용 고유 키
) implements SliceResponse.Cursor {

    public static AttractionCursor of(AttractionSearchItem item, SortType sortBy) {
        // 이름순 정렬
        if (sortBy == SortType.NAME) {
            return new AttractionCursor(null, item.name(), item.attractionId());
        }

        // 인기순(기본) 정렬
        return new AttractionCursor(item.bookmarkCount(), null, item.attractionId());
    }

}