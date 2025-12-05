package com.ssafy.backend.domain.attraction.entity;

import com.ssafy.backend.global.entity.BaseEntity;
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
}