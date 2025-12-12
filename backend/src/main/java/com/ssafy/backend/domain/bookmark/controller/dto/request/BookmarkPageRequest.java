package com.ssafy.backend.domain.bookmark.controller.dto.request;

import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;

public record BookmarkPageRequest(
        @Min(value = 1, message = "페이지는 1 이상이어야 합니다.")
        Integer page,

        @Min(value = 1, message = "사이즈는 1 이상이어야 합니다.")
        @Max(value = 50, message = "사이즈는 최대 50까지만 가능합니다.")
        Integer size
) {
    // ✨ Compact Constructor (괄호가 없는 생성자)
    // 여기서 null 체크 후 기본값을 할당하면, 그 값이 최종 필드에 저장됩니다.
    public BookmarkPageRequest {
        page = (page == null) ? 1 : page;
        size = (size == null) ? 10 : size;
    }
}