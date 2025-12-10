package com.ssafy.backend.domain.attraction.service.dto.request;

import com.ssafy.backend.domain.attraction.entity.Attraction;
import org.springframework.web.multipart.MultipartFile;

import java.math.BigDecimal;

public record AttractionCreateCommand(
        Long memberId,
        Long sidoId,
        Long gugunId,
        Long contentTypeId,
        String name,
        MultipartFile photo,
        String overview,
        String address,
        BigDecimal latitude,
        BigDecimal longitude
) {
    public Attraction toEntity(String photoUrl) {
        return Attraction.builder()
                .memberId(memberId)
                .sidoId(sidoId)
                .gugunId(gugunId)
                .contentTypeId(contentTypeId)
                .name(name)
                .photo(photoUrl)
                .overview(overview)
                .address(address)
                .latitude(latitude)
                .longitude(longitude)
                .build();
    }
}