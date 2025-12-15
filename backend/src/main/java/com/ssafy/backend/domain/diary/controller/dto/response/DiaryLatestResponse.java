package com.ssafy.backend.domain.diary.controller.dto.response;

import java.time.LocalDate;

public record DiaryLatestResponse(
        Long diaryId,
        String attractionName,
        String memberName,
        LocalDate visitDate,
        String photo,
        String content
) {}
