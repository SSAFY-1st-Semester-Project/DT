package com.ssafy.backend.domain.attraction.controller.dto.cursor;

import com.ssafy.backend.domain.attraction.controller.dto.item.AttractionSearchItem;
import com.ssafy.backend.global.response.SliceResponse;

public record AttractionCursor(
        Integer bookmarkCount,  // 인기순 정렬
        String name,            // 이름순 정렬
        Long id                 // 중복 방지용 고유 키
) implements SliceResponse.Cursor {

    public static Generator<AttractionSearchItem, AttractionCursor> generator(String sortCondition) {
        if ("NAME".equalsIgnoreCase(sortCondition)) {
            return item -> new AttractionCursor(null, item.name(), item.attractionId());
        }

        return item -> new AttractionCursor(item.bookmarkCount(), null, item.attractionId());
    }

}