package com.ssafy.backend.domain.attraction.dto.request;

import com.ssafy.backend.domain.attraction.entity.Attraction;

import java.math.BigDecimal;

public record AttractionCreateRequest(
        Long sidoId,
        Long gugunId,
        Long contentTypeId,
        String name,
        String photo,
        String overview,
        String address,
        BigDecimal latitude,
        BigDecimal longitude
) {
    public Attraction toEntity(Long memberId) {
        return Attraction.builder()
                .memberId(memberId)
                .sidoId(sidoId)
                .gugunId(gugunId)
                .contentTypeId(contentTypeId)
                .name(name)
                .photo(photo)
                .overview(overview)
                .address(address)
                .latitude(latitude)
                .longitude(longitude)
                .build();
    }
}