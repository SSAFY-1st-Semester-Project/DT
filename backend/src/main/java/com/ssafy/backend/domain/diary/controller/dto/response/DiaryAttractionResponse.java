package com.ssafy.backend.domain.diary.controller.dto.response;

import java.time.LocalDate;

public record DiaryAttractionResponse(
        Long diaryId,
        Long memberId,
        String memberName,
        LocalDate visitDate,
        String photo,
        String content
) {}