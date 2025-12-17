package com.ssafy.backend.global.ai.service;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.ssafy.backend.global.ai.dto.AnalysisResult;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestClient;

import java.util.List;
import java.util.Map;

@Slf4j
@Service
@RequiredArgsConstructor
public class OpenAIService {

    @Value("${openai.url}")
    private String apiUrl;

    @Value("${openai.api-key}")
    private String apiKey;

    @Value("${openai.model}")
    private String model;

    private final ObjectMapper objectMapper;

    public AnalysisResult analyzeDiary(String diaryContent) {

        // 1. 시스템 프롬프트 (developer 역할에게 줄 내용)
        String systemPrompt = """
            당신은 여행 일기 감정 분석 전문가입니다.
            사용자의 일기를 읽고, 아래 [감정 분류 기준] 중 가장 적절한 감정 하나를 선택하여 ID와 점수를 반환하세요.
            
            [감정 분류 기준]
            ID 1: 힐링/여유 (지친 마음을 달래주는 편안한 휴식)
            ID 2: 신남/활기 (에너지가 넘치고 즐거운 경험)
            ID 3: 낭만/감성 (분위기 있고 감성적인 무드)
            ID 4: 성취감 (땀 흘려 도전하고 해냈을 때의 뿌듯함)
            ID 5: 차분함/사색 (조용히 나를 돌아보는 시간)
            ID 6: 경이로움 (압도적인 대자연과 마주하는 순간)
            ID 7: 짜릿함/스릴 (심장이 쫄깃해지는 강렬한 자극)
            ID 8: 그리움/향수 (옛 기억을 걷는 아련한 시간 여행)
            ID 9: 미식 (맛있는 음식으로 채우는 확실한 행복)
            
            [분석 방법]
            1. 일기의 내용, 단어, 분위기를 분석하여 위 목록 중 가장 일치하는 감정 ID를 하나 고르세요.
            2. 그 감정이 얼마나 강하게 드러나는지 0~100 사이의 점수(score)로 매기세요.
            
            [응답 형식]
            반드시 아래 JSON 형식으로만 응답하세요. (마크다운 금지)
            예시: {"emotionTypeId": 2, "score": 88.5}
            """;

        // 2. 메시지 구성 (Developer 역할 분리)
        Map<String, Object> requestMap = Map.of(
                "model", model,
                "messages", List.of(
                        // [테스트] developer 역할 사용 (프록시가 허용하는지 검증)
                        Map.of("role", "developer", "content", systemPrompt),
                        Map.of("role", "user", "content", diaryContent)
                )
        );

        try {
            // 3. [핵심] 객체를 우리가 직접 JSON 문자열로 만듦 (포맷 이슈 원천 봉쇄)
            String jsonBody = objectMapper.writeValueAsString(requestMap);

            log.info(">> [Developer 테스트] 전송   : {}", jsonBody);

            RestClient restClient = RestClient.builder()
                    .baseUrl(apiUrl)
                    .defaultHeader("Authorization", "Bearer " + apiKey)
                    .defaultHeader("Content-Type", "application/json")
                    .defaultHeader("User-Agent", "Mozilla/5.0")
                    .build();

            String responseString = restClient.post()
                    .body(jsonBody) // 문자열 그대로 전송
                    .retrieve()
                    .body(String.class);

            JsonNode rootNode = objectMapper.readTree(responseString);
            String contentString = rootNode.path("choices").get(0).path("message").path("content").asText();

            contentString = contentString.replaceAll("```json", "").replaceAll("```", "").trim();
            log.info(">> 분석 결과(Raw): {}", contentString);

            return objectMapper.readValue(contentString, AnalysisResult.class);

        } catch (Exception e) {
            log.error("AI 분석 실패 (Developer 역할 테스트): {}", e.getMessage());
            return new AnalysisResult(5L, 0.0);
        }
    }
}