package com.ssafy.backend.domain.attraction.controller.dto.response;

public record AttractionCreateResponse(
        Long id
) {
    public static AttractionCreateResponse from(Long id) {
        return new AttractionCreateResponse(id);
    }
}