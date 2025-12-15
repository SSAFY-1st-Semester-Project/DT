package com.ssafy.backend.domain.diary.controller.dto.request;

import com.ssafy.backend.domain.diary.service.dto.request.DiaryCalendarCommand;
import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;

public record DiaryCalendarRequest(
        @NotNull(message = "연도를 입력해주세요.")
        Integer year,

        @NotNull(message = "월을 입력해주세요.")
        @Min(value = 1, message = "1월부터 입력 가능합니다.")
        @Max(value = 12, message = "12월까지만 입력 가능합니다.")
        Integer month
) {
    public DiaryCalendarCommand toCommand(Long memberId) {
        return new DiaryCalendarCommand(
                memberId,
                year,
                month);
    }
}