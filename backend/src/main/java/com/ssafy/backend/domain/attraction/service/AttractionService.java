package com.ssafy.backend.domain.attraction.service;

import com.ssafy.backend.domain.attraction.dto.AttractionDetail;
import com.ssafy.backend.domain.attraction.dto.command.AttractionCreateCommand;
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
    public Long registerAttraction(AttractionCreateCommand command) {
        // 추후에 AWS S3를 사용하여 URL 반환하도록 변경 필요
        String photoUrl = "https://picsum.photos/" + (int) (200 + Math.random() * 10);

        Attraction attraction = command.toEntity(photoUrl);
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