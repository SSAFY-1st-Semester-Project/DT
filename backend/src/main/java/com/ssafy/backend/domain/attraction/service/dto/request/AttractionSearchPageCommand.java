package com.ssafy.backend.domain.attraction.service.dto.request;

import com.ssafy.backend.domain.attraction.SortType;
import com.ssafy.backend.domain.attraction.controller.dto.cursor.AttractionCursor;

import java.math.BigDecimal;
import java.util.List;

public record AttractionSearchPageCommand(
        Long memberId,
        BigDecimal minLat,
        BigDecimal maxLat,
        BigDecimal minLng,
        BigDecimal maxLng,
        List<Long> contentTypeIds,
        List<Long> emotionTypeIds,
        boolean onlyMine,
        String keyword,
        SortType sortBy,
        int size,
        AttractionCursor cursor
) {}
