package com.ssafy.backend.domain.diary.service.dto.request;

import com.ssafy.backend.domain.diary.entity.Diary;
import org.springframework.web.multipart.MultipartFile;

import java.time.LocalDate;

public record DiaryCreateCommand(
        Long memberId,
        Long attractionId,
        MultipartFile photo,
        String content,
        LocalDate visitDate,
        boolean isPublic
) {
    public Diary toEntity(String photoUrl) {
        return Diary.builder()
                .memberId(memberId)
                .attractionId(attractionId)
                .photo(photoUrl)
                .content(content)
                .visitDate(visitDate)
                .isPublic(isPublic)
                .build();
    }
}