package com.ssafy.backend.domain.diary.controller.dto.response;

public record DiaryCreateResponse(
        Long id
) {
    public static DiaryCreateResponse from(Long id) {
        return new DiaryCreateResponse(id);
    }
}
