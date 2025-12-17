package com.ssafy.backend.global.ai.scheduler;

import com.ssafy.backend.domain.diary.entity.Diary;
import com.ssafy.backend.global.ai.dto.AnalysisResult;
import com.ssafy.backend.global.ai.repository.AiRepository;
import com.ssafy.backend.global.ai.service.OpenAIService;
import lombok.RequiredArgsConstructor;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
@RequiredArgsConstructor
public class AiPipelineScheduler {

    private final AiRepository aiRepository;
    private final OpenAIService openAIService;

    @Scheduled(fixedDelay = 60000) // 1분마다
    public void runPhase1() {
        // 1. [Reader] DB에서 일기 꺼내오기
        List<Diary> diaries = aiRepository.findUnanalyzedDiaries(10);
        
        if (diaries.isEmpty()) return; // 일기 없으면 퇴근

        for (Diary diary : diaries) {
            // 2. [Processor] AI에게 물어보기
            AnalysisResult result = openAIService.analyzeDiary(diary.getContent());

            // 3. [Writer] 결과 저장하기
            // (트랜잭션 처리는 나중에 고민하고 일단 메서드 호출 흐름부터)
            saveResult(diary, result);
        }
    }

    private void saveResult(Diary diary, AnalysisResult result) {
        aiRepository.insertAnalysisLog(diary.getId(), result.emotionTypeId());
        aiRepository.updateDiaryAnalysisStatus(diary.getId());
        
        if (diary.getAttractionId() != null) {
            aiRepository.upsertAttractionStat(
                diary.getAttractionId(), 
                result.emotionTypeId(),
                result.score()
            );
        }
    }
}