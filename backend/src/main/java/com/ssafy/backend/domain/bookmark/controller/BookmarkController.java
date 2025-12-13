package com.ssafy.backend.domain.bookmark.controller;

import com.ssafy.backend.domain.bookmark.controller.dto.request.BookmarkPageRequest;
import com.ssafy.backend.domain.bookmark.controller.dto.response.BookmarkCheckResponse;
import com.ssafy.backend.domain.bookmark.controller.dto.response.BookmarkedAttractionResponse;
import com.ssafy.backend.domain.bookmark.service.BookmarkService;
import com.ssafy.backend.domain.bookmark.service.dto.response.BookmarkedAttractionInfo;
import com.ssafy.backend.global.annotation.CurrentMemberId;
import com.ssafy.backend.global.response.ApiResponse;
import com.ssafy.backend.global.response.PageResponse;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/bookmark")
@RequiredArgsConstructor
public class BookmarkController {

    private final BookmarkService bookmarkService;

    @GetMapping("/attraction/{attractionId}")
    public ApiResponse<BookmarkCheckResponse> checkBookmark(
            @CurrentMemberId Long memberId,
            @PathVariable Long attractionId
    ) {
        boolean isBookmarked = bookmarkService.isBookmarked(memberId, attractionId);
        return ApiResponse.onSuccess(BookmarkCheckResponse.of(isBookmarked));
    }

    @PostMapping("/attraction/{attractionId}")
    public ApiResponse<Void> addBookmark(
            @CurrentMemberId Long memberId,
            @PathVariable Long attractionId
    ) {
        bookmarkService.addBookmark(memberId, attractionId);
        return ApiResponse.onSuccess(null);
    }

    @DeleteMapping("/attraction/{attractionId}")
    public ApiResponse<Void> deleteBookmark(
            @CurrentMemberId Long memberId,
            @PathVariable Long attractionId
    ) {
        bookmarkService.deleteBookmark(memberId, attractionId);
        return ApiResponse.onSuccess(null);
    }

    @GetMapping("/me")
    public ApiResponse<PageResponse<BookmarkedAttractionResponse>> getMyBookmarks(
            @CurrentMemberId Long memberId,
            @Valid BookmarkPageRequest pageRequest
            ) {
        PageResponse<BookmarkedAttractionInfo> serviceResponse = bookmarkService.getMyBookmarks(
                memberId,
                pageRequest.page(),
                pageRequest.size()
        );

        PageResponse<BookmarkedAttractionResponse> response = serviceResponse.map(BookmarkedAttractionResponse::of);

        return ApiResponse.onSuccess(response);
    }

}
