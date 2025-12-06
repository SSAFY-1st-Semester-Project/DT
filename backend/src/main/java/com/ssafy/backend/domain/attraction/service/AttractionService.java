package com.ssafy.backend.domain.attraction.service;

import com.ssafy.backend.domain.attraction.dto.AttractionCreateRequest;
import com.ssafy.backend.domain.attraction.entity.Attraction;
import com.ssafy.backend.domain.attraction.repository.AttractionRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@RequiredArgsConstructor
@Service
public class AttractionService {
    private final AttractionRepository attractionRepository;

    @Transactional
    public Long registAttraction(Long memberId, AttractionCreateRequest attractionCreateRequest) {
        Attraction attraction = attractionCreateRequest.toEntity(memberId);
        attractionRepository.save(attraction);

        return attraction.getId();
    }

    @Transactional
    public void deleteAttraction(Long memberId, Long attractionId) {
        attractionRepository.softDelete(memberId, attractionId);
    }
}