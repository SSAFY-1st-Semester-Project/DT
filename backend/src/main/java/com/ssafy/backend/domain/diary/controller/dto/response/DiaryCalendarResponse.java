package com.ssafy.backend.domain.diary.controller.dto.response;

import java.time.LocalDate;

public record DiaryCalendarResponse(
        LocalDate visitDate,
        int count
) {}