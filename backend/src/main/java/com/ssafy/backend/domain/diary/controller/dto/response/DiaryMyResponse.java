package com.ssafy.backend.domain.diary.controller.dto.response;

import java.time.LocalDate;

public record DiaryMyResponse(
        Long diaryId,
        Long attractionId,
        String attractionName,
        String address,
        String content,
        LocalDate visitDate,
        String photo,
        boolean isPublic
) {}
