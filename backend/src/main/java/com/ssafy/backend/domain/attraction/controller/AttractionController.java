package com.ssafy.backend.domain.attraction.controller;

import com.ssafy.backend.domain.attraction.dto.AttractionCreateRequest;
import com.ssafy.backend.domain.attraction.dto.AttractionCreateResponse;
import com.ssafy.backend.domain.attraction.service.AttractionService;
import com.ssafy.backend.global.annotation.CurrentMemberId;
import com.ssafy.backend.global.response.ApiResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RequiredArgsConstructor
@RestController
@RequestMapping("/api/v1/attraction")
public class AttractionController {
    private final AttractionService attractionService;

    @PostMapping
    public ApiResponse<AttractionCreateResponse> registAttraction(@CurrentMemberId Long memberId, @RequestBody AttractionCreateRequest attractionCreateRequest) {
        Long attractionId = attractionService.registAttraction(memberId, attractionCreateRequest);
        AttractionCreateResponse attractionCreateResponse = AttractionCreateResponse.from(attractionId);

        return ApiResponse.onSuccess(attractionCreateResponse);
    }
}