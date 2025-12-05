package com.ssafy.backend.domain.stat;

import com.ssafy.backend.global.entity.BaseEntity;
import lombok.Getter;
import lombok.NoArgsConstructor;

@Getter
@NoArgsConstructor
public class AttractionEmotionStat extends BaseEntity {
    private Long attractionId;
    private Long emotionTypeId;
    private int count; // 감정 언급 횟수
    private double score; // 베이지안 스코어
}
