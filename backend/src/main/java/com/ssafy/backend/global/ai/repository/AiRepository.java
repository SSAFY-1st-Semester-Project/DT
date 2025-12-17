package com.ssafy.backend.global.ai.repository;

import com.ssafy.backend.domain.diary.entity.Diary;
import org.apache.ibatis.annotations.Mapper;

import java.util.List;

@Mapper
public interface AiRepository {

    // 1. [Reader] 분석 안 된 일기 조회 (삭제 안 된 것만)
    List<Diary> findUnanalyzedDiaries(int limit);

    // 2. [Writer] 일기 분석 로그 저장 (diary_emotion_analysis)
    void insertAnalysisLog(Long diaryId, Long emotionTypeId);

    // 3. [Writer] 일기 테이블 분석 여부 갱신 (diary)
    void updateDiaryAnalysisStatus(Long diaryId);

    // 4. [Writer] 여행지별 감정 통계 Upsert (attraction_emotion_stat)
    void upsertAttractionStat(Long attractionId, Long emotionTypeId, double score);// 스키마 score가 DOUBLE임
}