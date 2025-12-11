package com.ssafy.backend.domain.attraction.entity;

import com.ssafy.backend.global.entity.BaseEntity;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;

@Getter
@NoArgsConstructor
public class Attraction extends BaseEntity {
    private Long id;
    private Long memberId;
    private Long sidoId;
    private Long gugunId;
    private Long contentTypeId;
    private Long emotionTypeId;
    private String name;
    private String photo;
    private BigDecimal latitude;
    private BigDecimal longitude;
    private String address;
    private String overview;
    private boolean isDeleted;

    @Builder
    public Attraction(Long memberId, Long sidoId, Long gugunId, Long contentTypeId, Long emotionTypeId, String name, String photo, BigDecimal latitude, BigDecimal longitude, String address, String overview) {
        this.memberId = memberId;
        this.sidoId = sidoId;
        this.gugunId = gugunId;
        this.contentTypeId = contentTypeId;
        this.emotionTypeId = emotionTypeId;
        this.name = name;
        this.photo = photo;
        this.latitude = latitude;
        this.longitude = longitude;
        this.address = address;
        this.overview = overview;
    }
}