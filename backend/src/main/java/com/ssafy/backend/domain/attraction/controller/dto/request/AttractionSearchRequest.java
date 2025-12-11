package com.ssafy.backend.domain.attraction.controller.dto.request;

import com.ssafy.backend.domain.attraction.SortType;
import com.ssafy.backend.domain.attraction.service.dto.request.AttractionSearchPageCommand;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;

import java.math.BigDecimal;
import java.util.List;

public record AttractionSearchRequest(
        @NotNull
        BigDecimal minLat,
        @NotNull
        BigDecimal maxLat,
        @NotNull
        BigDecimal minLng,
        @NotNull
        BigDecimal maxLng,
        @NotNull
        List<Long> contentTypeIds,
        @NotNull
        List<Long> emotionTypeIds,
        boolean onlyMine,
        @NotNull
        String keyword,
        @NotNull
        String sortBy,
        @Positive
        int size,
        Integer lastCursorId,
        String lastName,
        Integer lastBookmarkCount
) {
    public AttractionSearchPageCommand toCommand(Long memberId) {
        return new AttractionSearchPageCommand(
                memberId,
                minLat,
                maxLat,
                minLng,
                maxLng,
                contentTypeIds,
                emotionTypeIds,
                onlyMine,
                keyword,
                SortType.from(sortBy),
                size,
                lastCursorId,
                lastName,
                lastBookmarkCount
        );
    }
}