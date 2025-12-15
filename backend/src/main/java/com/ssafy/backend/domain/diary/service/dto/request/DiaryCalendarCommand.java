package com.ssafy.backend.domain.diary.service.dto.request;

public record DiaryCalendarCommand(
        Long memberId,
        Integer year,
        Integer month
) {}
