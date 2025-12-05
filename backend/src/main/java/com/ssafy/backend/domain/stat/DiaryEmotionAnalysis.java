package com.ssafy.backend.domain.stat;

import lombok.Getter;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Getter
@NoArgsConstructor
public class DiaryEmotionAnalysis {
    private Long id;
    private Long diaryId;
    private Long emotionTypeId;
    private LocalDateTime createdAt;
}
