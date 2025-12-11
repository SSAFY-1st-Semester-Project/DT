package com.ssafy.backend.domain.bookmark.controller;

import com.ssafy.backend.domain.bookmark.controller.dto.response.BookmarkCheckResponse;
import com.ssafy.backend.domain.bookmark.service.BookmarkService;
import com.ssafy.backend.global.annotation.CurrentMemberId;
import com.ssafy.backend.global.response.ApiResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/bookmark")
@RequiredArgsConstructor
public class BookmarkController {

    private final BookmarkService bookmarkService;

    @GetMapping("/attraction/{attractionId}")
    public ApiResponse<BookmarkCheckResponse> checkBookmark(
            @PathVariable Long attractionId,
            @CurrentMemberId Long memberId
    ) {
        boolean isBookmarked = bookmarkService.isBookmarked(memberId, attractionId);
        return ApiResponse.onSuccess(BookmarkCheckResponse.of(isBookmarked));
    }

    @PostMapping("/attraction/{attractionId}")
    public ApiResponse<Void> addBookmark(
            @PathVariable Long attractionId,
            @CurrentMemberId Long memberId
    ) {
        bookmarkService.addBookmark(memberId, attractionId);
        return ApiResponse.onSuccess(null);
    }

    @DeleteMapping("/attraction/{attractionId}")
    public ApiResponse<Void> deleteBookmark(
            @PathVariable Long attractionId,
            @CurrentMemberId Long memberId
    ) {
        bookmarkService.deleteBookmark(memberId, attractionId);
        return ApiResponse.onSuccess(null);
    }


}
