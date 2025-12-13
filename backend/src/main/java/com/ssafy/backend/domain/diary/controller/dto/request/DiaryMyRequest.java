package com.ssafy.backend.domain.diary.controller.dto.request;

import com.ssafy.backend.domain.diary.service.dto.request.DiaryMyCommand;
import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;

import java.time.LocalDate;

public record DiaryMyRequest(
        @NotNull(message = "날짜를 선택해주세요.")
        LocalDate date,
        @Min(value = 1, message = "페이지는 1 이상이어야 합니다.")
        Integer page,

        @Min(value = 1, message = "사이즈는 1 이상이어야 합니다.")
        @Max(value = 50, message = "사이즈는 최대 50까지만 가능합니다.")
        Integer size
) {
    public DiaryMyRequest {
        page = (page == null) ? 1 : page;
        size = (size == null) ? 10 : size;
    }

    public DiaryMyCommand toCommand(Long memberId) {
        return new DiaryMyCommand(
                memberId,
                date,
                page,
                size
        );
    }
}
