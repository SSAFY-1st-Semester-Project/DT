package com.ssafy.backend.domain.ai.dto;

public record AnalysisResult(
    Long emotionTypeId,  // 감정 ID (1:기쁨, 2:슬픔...)
    double score       // 점수 (0~100)
) {}