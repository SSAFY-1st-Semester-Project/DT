package com.ssafy.backend.domain.ai.repository;

import com.ssafy.backend.domain.attraction.controller.dto.response.AiReportResponse;
import com.ssafy.backend.domain.diary.entity.Diary;
import org.apache.ibatis.annotations.Mapper;

import java.util.List;

@Mapper
public interface AiRepository {

    // 분석 안 된 일기 조회
    List<Diary> findUnanalyzedDiaries(int limit);

    // (diary_emotion_analysis)
    void insertAnalysisLog(Long diaryId, Long emotionTypeId);

    // 일기 테이블 분석 여부 갱신 (diary)
    void updateDiaryAnalysisStatus(Long diaryId);

    // 여행지별 감정 통계 Upsert (attraction_emotion_stat)
    void upsertAttractionStat(Long attractionId, Long emotionTypeId, double score);

    // phase 2
    List<Long> findUpdatedAttractions();
    Long findDominantEmotion(Long attractionId);
    List<String> findDiaryContentsForReport(Long attractionId, Long emotionTypeId);
    void insertAiReport(Long attractionId, Long emotionTypeId, String reportContent);

    AiReportResponse findLatestReportByAttractionId(Long attractionId);
}