package com.ssafy.backend.domain.diary.controller.dto.request;

import com.ssafy.backend.domain.diary.service.dto.request.DiaryUpdateCommand;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.PastOrPresent;
import jakarta.validation.constraints.Size;
import org.springframework.web.multipart.MultipartFile;

import java.time.LocalDate;

public record DiaryUpdateRequest(
        @NotNull(message = "여행지를 선택해주세요.")
        Long attractionId,
        MultipartFile photo,
        @NotBlank(message = "내용을 입력해주세요.")
        @Size(max = 300, message = "내용은 300자 이내로 작성해주세요.")
        String content,
        @NotNull(message = "방문 날짜를 입력해주세요.")
        @PastOrPresent(message = "미래의 날짜는 선택할 수 없습니다.")
        LocalDate visitDate,
        boolean isPublic
) {
    public DiaryUpdateCommand toCommand(Long memberId, Long diaryId) {
        return new DiaryUpdateCommand(
                memberId,
                diaryId,
                attractionId,
                photo,
                content,
                visitDate,
                isPublic
        );
    }
}
