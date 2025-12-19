package com.ssafy.backend.domain.ai.service;

import com.ssafy.backend.domain.ai.repository.AiRepository;
import com.ssafy.backend.domain.attraction.controller.dto.response.AiReportResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@RequiredArgsConstructor
@Service
public class AiService {
    private final AiRepository aiRepository;

    @Transactional(readOnly = true)
    public AiReportResponse getAiReport(Long attractionId) {
        return aiRepository.findLatestReportByAttractionId(attractionId);
    }
}
