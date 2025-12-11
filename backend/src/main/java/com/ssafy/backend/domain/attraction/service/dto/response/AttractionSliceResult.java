package com.ssafy.backend.domain.attraction.service.dto.response;

import com.ssafy.backend.domain.attraction.controller.dto.item.AttractionSearchItem;
import java.util.List;

public record AttractionSliceResult(
        List<AttractionSearchItem> data,
        boolean hasNext,
        int totalCount
) {
    public static AttractionSliceResult of(List<AttractionSearchItem> data, boolean hasNext, int totalCount) {
        return new AttractionSliceResult(data, hasNext, totalCount);
    }
}