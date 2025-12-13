package com.ssafy.backend.domain.diary.service.dto.request;

public record DiaryAttractionCommand(
        Long attractionId,
        int page,
        int size
) {}