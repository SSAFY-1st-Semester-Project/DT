package com.ssafy.backend.domain.attraction.controller;

import com.ssafy.backend.domain.ai.service.AiService;
import com.ssafy.backend.domain.attraction.controller.dto.cursor.AttractionCursor;
import com.ssafy.backend.domain.attraction.controller.dto.item.AttractionSearchItem;
import com.ssafy.backend.domain.attraction.controller.dto.request.AttractionCreateRequest;
import com.ssafy.backend.domain.attraction.controller.dto.request.AttractionSearchRequest;
import com.ssafy.backend.domain.attraction.controller.dto.response.AiReportResponse;
import com.ssafy.backend.domain.attraction.controller.dto.response.AttractionCreateResponse;
import com.ssafy.backend.domain.attraction.controller.dto.response.AttractionDetailResponse;
import com.ssafy.backend.domain.attraction.controller.dto.response.AttractionTrendResponse;
import com.ssafy.backend.domain.attraction.service.AttractionService;
import com.ssafy.backend.domain.attraction.service.dto.request.AttractionCreateCommand;
import com.ssafy.backend.domain.attraction.service.dto.request.AttractionSearchPageCommand;
import com.ssafy.backend.domain.attraction.service.dto.response.AttractionDetail;
import com.ssafy.backend.domain.attraction.service.dto.response.AttractionSliceResult;
import com.ssafy.backend.domain.attraction.service.dto.response.AttractionTrendInfo;
import com.ssafy.backend.domain.bookmark.service.BookmarkService;
import com.ssafy.backend.domain.region.service.RegionService;
import com.ssafy.backend.global.annotation.CurrentMemberId;
import com.ssafy.backend.global.response.ApiResponse;
import com.ssafy.backend.global.response.SliceResponse;
import jakarta.validation.Valid;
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
    private final RegionService regionService;
    private final AiService aiService;

    @PostMapping(consumes = MediaType.MULTIPART_FORM_DATA_VALUE)
    public ApiResponse<AttractionCreateResponse> registerAttraction(@CurrentMemberId Long memberId, @ModelAttribute AttractionCreateRequest request) {
        Long sidoId = regionService.getSidoIdByCode(request.sidoCode());
        Long gugunId = regionService.getGugunIdByCodes(request.sidoCode(), request.gugunCode());

        AttractionCreateCommand command = request.toCommand(memberId, sidoId, gugunId);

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

    @PostMapping("/search")
    public ApiResponse<SliceResponse<AttractionSearchItem, AttractionCursor>> searchAttractions(
            @CurrentMemberId Long memberId,
            @RequestBody @Valid AttractionSearchRequest request
    ) {
        AttractionSearchPageCommand command = request.toCommand(memberId);

        AttractionSliceResult result = attractionService.searchAttractions(command);

        return ApiResponse.onSuccess(
                SliceResponse.of(
                        result.data(),
                        result.hasNext(),
                        result.totalCount(),
                        AttractionCursor.generator(request.sortBy())
                )
        );
    }

    @GetMapping("/popular")
    public ApiResponse<List<AttractionTrendResponse>> getPopularAttractions() {
        List<AttractionTrendInfo> result = attractionService.getPopularAttractions();

        List<AttractionTrendResponse> response = result.stream()
                .map(AttractionTrendResponse::of)
                .toList();

        return ApiResponse.onSuccess(response);
    }

    @GetMapping("/recent")
    public ApiResponse<List<AttractionTrendResponse>> getRecentAttractions() {
        List<AttractionTrendInfo> result = attractionService.getRecentAttractions();

        List<AttractionTrendResponse> response = result.stream()
                .map(AttractionTrendResponse::of)
                .toList();

        return ApiResponse.onSuccess(response);
    }

    @GetMapping("/{attractionId}/report")
    public ApiResponse<AiReportResponse> getAiReport(@PathVariable("attractionId") Long attractionId) {
        AiReportResponse response = aiService.getAiReport(attractionId);

        return ApiResponse.onSuccess(response);
    }
}