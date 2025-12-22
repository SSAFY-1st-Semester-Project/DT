package com.ssafy.backend.domain.diary.controller.dto.request;

import com.ssafy.backend.domain.diary.service.dto.request.DiaryAttractionCommand;
import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;

public record DiaryAttractionRequest(
        Long diaryId,
        @Min(value = 1, message = "페이지는 1 이상이어야 합니다.")
        Integer page,
        @Min(value = 1, message = "사이즈는 1 이상이어야 합니다.")
        @Max(value = 100, message = "사이즈는 최대 100까지만 가능합니다.")
        Integer size
) {
    public DiaryAttractionRequest {
        page = (page == null) ? 1 : page;
        size = (size == null) ? 10 : size;
    }

    public DiaryAttractionCommand toCommand(Long attractionId) {
        return new DiaryAttractionCommand(
                diaryId,
                attractionId,
                page,
                size
        );
    }
}