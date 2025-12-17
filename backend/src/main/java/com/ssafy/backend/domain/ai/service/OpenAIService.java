package com.ssafy.backend.domain.ai.service;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.ssafy.backend.domain.ai.dto.AnalysisResult;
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

    // [Phase 1] 개별 일기 감정 분석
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

    // [Phase 2] 여행지 감정 리포트 생성
    public String generateReport(String attractionName, String emotionName, List<String> diaryContents) {
        String combinedDiaries = String.join("\n- ", diaryContents);

        String instructions = """
            당신은 감성적인 여행 에세이 작가이자 데이터 분석가입니다.
            사람들이 '%s'에서 가장 많이 느낀 감정은 '%s'입니다.
            
            아래 [방문객 일기 모음]을 꼼꼼히 읽고, 이곳이 왜 그런 감정을 주는지 분석하여 '2~3문장 이내의 매력적인 소개글'을 작성해주세요.
            
            [작성 가이드]
            1. 톤앤매너: 
               - 부드럽고 정중한 '해요'체 또는 '합니다'체를 사용하세요. (예: "매력적이라는 의견이 많습니다.", "완벽한 장소입니다.")
               - 너무 딱딱한 보고서 말투보다는, 여행 잡지의 소개글처럼 감성적인 표현을 섞어주세요.
            2. 필수 포함 내용:
               - 방문객들이 공통적으로 언급하는 구체적인 포인트 (예: 햇살, 바람, 야경, 특정 메뉴 등)를 자연스럽게 녹여내세요.
               - 이 장소가 해당 감정('%s')을 느끼기에 왜 완벽한지 설명해주세요.
            3. 분량: 반드시 2~3문장, 공백 포함 150자 내로 간결하게 요약하세요.
            4. 절대 금지: "일기 내용에 따르면", "데이터를 분석해보니" 같은 기계적인 서두는 빼고, 자연스럽게 시작하세요.
            """.formatted(attractionName, emotionName, emotionName);

        String userContent = instructions + "\n\n[방문객 일기 모음]\n- " + combinedDiaries;

        Map<String, Object> requestMap = Map.of(
                "model", model,
                "messages", List.of(
                        // Phase 2도 developer 역할 분리 (일관성 유지)
                        Map.of("role", "developer", "content", "당신은 감성적인 여행 리포트 작가입니다."),
                        Map.of("role", "user", "content", userContent)
                )
        );

        try {
            String jsonBody = objectMapper.writeValueAsString(requestMap);

            RestClient restClient = RestClient.builder()
                    .baseUrl(apiUrl)
                    .defaultHeader("Authorization", "Bearer " + apiKey)
                    .defaultHeader("Content-Type", "application/json")
                    .defaultHeader("User-Agent", "Mozilla/5.0")
                    .build();

            String responseString = restClient.post()
                    .body(jsonBody)
                    .retrieve()
                    .body(String.class);

            JsonNode rootNode = objectMapper.readTree(responseString);
            String report = rootNode.path("choices").get(0).path("message").path("content").asText();

            // 마크다운 제거 및 앞뒤 공백 제거
            return report.replaceAll("```json", "").replaceAll("```", "").trim();

        } catch (Exception e) {
            log.error("리포트 생성 중 오류: {}", e.getMessage());
            return "방문객들의 소중한 추억이 모여, 이곳만의 특별한 분위기를 만들고 있습니다.";
        }
    }
}