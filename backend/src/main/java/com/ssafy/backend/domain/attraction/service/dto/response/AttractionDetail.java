package com.ssafy.backend.domain.attraction.service.dto.response;

import java.math.BigDecimal;

public record AttractionDetail(
        Long memberId,
        Long attractionId,
        Long contentTypeId,
        Long emotionTypeId,
        String memberName,
        String attractionName,
        String photo,
        String overview,
        String address,
        BigDecimal latitude,
        BigDecimal longitude
) {}