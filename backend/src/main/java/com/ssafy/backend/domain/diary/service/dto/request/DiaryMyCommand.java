package com.ssafy.backend.domain.diary.service.dto.request;

import java.time.LocalDate;

public record DiaryMyCommand(
        Long memberId,
        LocalDate date,
        Integer page,
        Integer size
) {}
