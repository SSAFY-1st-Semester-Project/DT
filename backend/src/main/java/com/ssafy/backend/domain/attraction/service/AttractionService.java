package com.ssafy.backend.domain.attraction.service;

import com.ssafy.backend.domain.attraction.dto.AttractionDetail;
import com.ssafy.backend.domain.attraction.dto.request.AttractionCreateRequest;
import com.ssafy.backend.domain.attraction.entity.Attraction;
import com.ssafy.backend.domain.attraction.exception.NotFoundAttractionDetailException;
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
    public AttractionDetail getAttractionDetail(Long memberId, Long attractionId) {
        return attractionRepository.findAttractionDetail(memberId, attractionId)
                .orElseThrow(NotFoundAttractionDetailException::new);
    }

    @Transactional
    public void deleteAttraction(Long memberId, Long attractionId) {
        attractionRepository.softDelete(memberId, attractionId);
    }


}