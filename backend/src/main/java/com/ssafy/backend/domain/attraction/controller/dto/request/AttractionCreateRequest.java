package com.ssafy.backend.domain.attraction.controller.dto.request;

import com.ssafy.backend.domain.attraction.service.dto.request.AttractionCreateCommand;
import org.springframework.web.multipart.MultipartFile;

import java.math.BigDecimal;

public record AttractionCreateRequest(
        int sidoCode,
        int gugunCode,
        Long contentTypeId,
        String name,
        MultipartFile photo,
        String overview,
        String address,
        BigDecimal latitude,
        BigDecimal longitude
) {
    public AttractionCreateCommand toCommand(Long memberId, Long sidoId, Long gugunId) {
        return new AttractionCreateCommand(
                memberId,
                sidoId,
                gugunId,
                contentTypeId,
                name,
                photo,
                overview,
                address,
                latitude,
                longitude
        );
    }
}