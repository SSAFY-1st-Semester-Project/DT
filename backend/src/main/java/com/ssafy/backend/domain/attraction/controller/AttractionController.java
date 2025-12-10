package com.ssafy.backend.domain.attraction.controller;

import com.ssafy.backend.domain.attraction.controller.dto.request.AttractionCreateRequest;
import com.ssafy.backend.domain.attraction.controller.dto.response.AttractionCreateResponse;
import com.ssafy.backend.domain.attraction.controller.dto.response.AttractionDetailResponse;
import com.ssafy.backend.domain.attraction.controller.dto.response.AttractionPopularResponse;
import com.ssafy.backend.domain.attraction.service.AttractionService;
import com.ssafy.backend.domain.attraction.service.dto.request.AttractionCreateCommand;
import com.ssafy.backend.domain.attraction.service.dto.response.AttractionDetail;
import com.ssafy.backend.domain.bookmark.service.BookmarkService;
import com.ssafy.backend.global.annotation.CurrentMemberId;
import com.ssafy.backend.global.response.ApiResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RequiredArgsConstructor
@RestController
@RequestMapping("/api/v1/attraction")
public class AttractionController {
    private final AttractionService attractionService;
    private final BookmarkService bookmarkService;

    @PostMapping(consumes = MediaType.MULTIPART_FORM_DATA_VALUE)
    public ApiResponse<AttractionCreateResponse> registerAttraction(@CurrentMemberId Long memberId, @ModelAttribute AttractionCreateRequest request) {
        AttractionCreateCommand command = request.toCommand(memberId);

        Long attractionId = attractionService.registerAttraction(command);
        AttractionCreateResponse response = AttractionCreateResponse.from(attractionId);

        return ApiResponse.onSuccess(response);
    }

    @GetMapping("/{attractionId}")
    public ApiResponse<AttractionDetailResponse> getAttractionDetail(@CurrentMemberId Long memberId, @PathVariable Long attractionId) {
        AttractionDetail attractionDetail = attractionService.getAttractionDetail(attractionId);

        boolean isBookmarked = bookmarkService.isBookmarked(memberId, attractionId);
        int bookmarkCount = bookmarkService.getBookmarkCount(attractionId);

        AttractionDetailResponse response = AttractionDetailResponse.from(attractionDetail, isBookmarked, bookmarkCount);

        return ApiResponse.onSuccess(response);
    }

    @DeleteMapping("/{attractionId}")
    public ApiResponse<Void> deleteAttraction(@CurrentMemberId Long memberId, @PathVariable Long attractionId) {
        attractionService.deleteAttraction(memberId, attractionId);

        return ApiResponse.onSuccess(null);
    }

    @GetMapping("/popular")
    public ApiResponse<List<AttractionPopularResponse>> getPopularAttractions() {
        List<AttractionPopularResponse> response = attractionService.getPopularAttractions();

        return ApiResponse.onSuccess(response);
    }

    @GetMapping("/recent")
    public ApiResponse<List<AttractionPopularResponse>> getRecentAttractions() {
        List<AttractionPopularResponse> response = attractionService.getRecentAttractions();
        return ApiResponse.onSuccess(response);
    }
}