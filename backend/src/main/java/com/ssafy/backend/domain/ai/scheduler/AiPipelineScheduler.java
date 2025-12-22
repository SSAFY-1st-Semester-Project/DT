package com.ssafy.backend.domain.ai.scheduler;

import com.ssafy.backend.domain.ai.service.AiTaskService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

@Slf4j
@Component
@RequiredArgsConstructor
public class AiPipelineScheduler {
    private final AiTaskService aiTaskService;

    @Scheduled(fixedDelay = 600000000)
    public void runFullPipeline() {

        // [Step 1] 일기 분석 실행
        boolean hasWorkDone = aiTaskService.executePhase1();

        // [Step 2] 분석된 일기가 있을 때만 -> 통계 갱신 및 리포트 작성 실행
        if (hasWorkDone) {
            log.info(">> Phase 1 완료. 이어서 Phase 2를 실행합니다.");
            aiTaskService.executePhase2();
        } else {
            // 분석할 일기가 없으면 Phase 2도 실행 안 함 (자원 절약)
        }
    }
}