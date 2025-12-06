package com.ssafy.backend.domain.attraction.controller;

import com.ssafy.backend.domain.attraction.dto.request.AttractionCreateRequest;
import com.ssafy.backend.domain.attraction.dto.response.AttractionCreateResponse;
import com.ssafy.backend.domain.attraction.dto.AttractionDetail;
import com.ssafy.backend.domain.attraction.dto.response.AttractionResponse;
import com.ssafy.backend.domain.attraction.service.AttractionService;
import com.ssafy.backend.global.annotation.CurrentMemberId;
import com.ssafy.backend.global.response.ApiResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

@RequiredArgsConstructor
@RestController
@RequestMapping("/api/v1/attraction")
public class AttractionController {
    private final AttractionService attractionService;

    @PostMapping
    public ApiResponse<AttractionCreateResponse> registAttraction(@CurrentMemberId Long memberId, @RequestBody AttractionCreateRequest request) {
        Long attractionId = attractionService.registAttraction(memberId, request);
        AttractionCreateResponse response = AttractionCreateResponse.from(attractionId);

        return ApiResponse.onSuccess(response);
    }

    @GetMapping("/{attractionId}")
    public ApiResponse<AttractionResponse> getAttraction(@CurrentMemberId Long memberId, @PathVariable Long attractionId) {
        AttractionDetail attractionDetail = attractionService.getAttractionDetail(memberId, attractionId);
        AttractionResponse response = AttractionResponse.from(attractionDetail);

        return ApiResponse.onSuccess(response);
    }

    @DeleteMapping("/{attractionId}")
    public ApiResponse<Void> deleteAttraction(@CurrentMemberId Long memberId, @PathVariable Long attractionId) {
        attractionService.deleteAttraction(memberId, attractionId);

        return ApiResponse.onSuccess(null);
    }
}