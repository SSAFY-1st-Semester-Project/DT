package com.ssafy.backend.domain.ai.service;

import com.ssafy.backend.domain.ai.repository.AiRepository;
import com.ssafy.backend.domain.attraction.repository.AttractionRepository;
import com.ssafy.backend.domain.diary.entity.Diary;
import com.ssafy.backend.domain.ai.dto.AnalysisResult;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.support.TransactionTemplate;

import java.util.List;
import java.util.Map;

@Slf4j
@RequiredArgsConstructor
@Service
public class AiTaskService {

    private final AiRepository aiRepository;
    private final AttractionRepository attractionRepository;
    private final OpenAIService openAIService;
    private final TransactionTemplate transactionTemplate;

    // 감정 ID별 이름 매핑 (리포트용)
    private final Map<Long, String> emotionNames = Map.of(
        1L, "힐링/여유", 2L, "신남/활기", 3L, "낭만/감성", 
        4L, "성취감", 5L, "차분함/사색", 6L, "경이로움", 
        7L, "짜릿함/스릴", 8L, "그리움/향수", 9L, "미식"
    );

    // [Phase 1] 일기 분석 (TransactionTemplate 적용)
    public boolean executePhase1() {
        List<Diary> diaries = aiRepository.findUnanalyzedDiaries(10);
        
        if (diaries.isEmpty()) return false;

        log.info("Phase 1: {}개의 일기 분석 시작", diaries.size());
        
        for (Diary diary : diaries) {
            try {
                // AI 분석은 트랜잭션 밖에서 (API 호출이 길어질 수 있으므로)
                AnalysisResult result = openAIService.analyzeDiary(diary.getContent());
                
                // DB 저장만 트랜잭션으로 묶음 (개별 커밋)
                transactionTemplate.executeWithoutResult(status -> {
                    aiRepository.insertAnalysisLog(diary.getId(), result.emotionTypeId());
                    aiRepository.updateDiaryAnalysisStatus(diary.getId());
                    if (diary.getAttractionId() != null) {
                        aiRepository.upsertAttractionStat(
                            diary.getAttractionId(), 
                            result.emotionTypeId(), 
                            result.score()
                        );
                    }
                });
            } catch (Exception e) {
                log.error("일기 분석 오류 (ID: {}): {}", diary.getId(), e.getMessage());
            }
        }
        return true;
    }

    // [Phase 2] 여행지 갱신 및 리포트 (트랜잭션 최적화 적용)
    public void executePhase2() {
        List<Long> attractionIds = aiRepository.findUpdatedAttractions();

        if (attractionIds.isEmpty()) return;

        log.info("Phase 2: {}개의 여행지 정보 갱신 시작", attractionIds.size());

        for (Long attractionId : attractionIds) {
            // STEP 1. [DB 읽기] 부분 수정
            Long currentEmotionId = attractionRepository.findCurrentAttractionEmotion(attractionId);
            Long newEmotionId = aiRepository.findDominantEmotion(attractionId);
            if (newEmotionId == null) continue;

            String attractionName = attractionRepository.findAttractionName(attractionId);
            if (attractionName == null) attractionName = "이 여행지";

            List<String> diaries = aiRepository.findDiaryContentsForReport(attractionId, newEmotionId);

            // STEP 2. [AI 처리]
            String reportContent = null;
            if (!diaries.isEmpty()) {
                String emotionName = emotionNames.getOrDefault(newEmotionId, "알 수 없음");
                reportContent = openAIService.generateReport(attractionName, emotionName, diaries);
            }

            // STEP 3. [DB 쓰기] (여기만 트랜잭션 걸어서 순식간에 처리)
            final String finalReport = reportContent;

            transactionTemplate.executeWithoutResult(status -> {
                // 1. 감정 ID 변경 (다를 경우만)
                if (!newEmotionId.equals(currentEmotionId)) {
                    log.info("여행지({}) 감정 변경: {} -> {}", attractionId, currentEmotionId, newEmotionId);
                    attractionRepository.updateAttractionEmotion(attractionId, newEmotionId);
                }

                // 2. 리포트 저장 (AI 응답이 있을 경우만)
                if (finalReport != null) {
                    aiRepository.insertAiReport(attractionId, newEmotionId, finalReport);
                }
            });
        }
    }
}