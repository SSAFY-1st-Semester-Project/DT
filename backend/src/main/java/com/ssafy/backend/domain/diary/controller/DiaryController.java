package com.ssafy.backend.domain.diary.controller;

import com.ssafy.backend.domain.diary.controller.dto.request.*;
import com.ssafy.backend.domain.diary.controller.dto.response.*;
import com.ssafy.backend.domain.diary.service.DiaryService;
import com.ssafy.backend.domain.diary.service.dto.request.*;
import com.ssafy.backend.global.annotation.CurrentMemberId;
import com.ssafy.backend.global.response.ApiResponse;
import com.ssafy.backend.global.response.PageResponse;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.MediaType;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RequiredArgsConstructor
@Validated
@RestController
@RequestMapping("/api/v1/diary")
public class DiaryController {
    private final DiaryService diaryService;

    @GetMapping("/latest")
    public ApiResponse<List<DiaryLatestResponse>> getLatestPublicDiaries() {
        List<DiaryLatestResponse> response = diaryService.getLatestPublicDiaries();

        return ApiResponse.onSuccess(response);
    }

    @GetMapping("/me/calendar")
    public ApiResponse<List<DiaryCalendarResponse>> getDiaryCalendar(@CurrentMemberId Long memberId,
                                                                     @ModelAttribute @Valid DiaryCalendarRequest request) {
        DiaryCalendarCommand command = request.toCommand(memberId);

        List<DiaryCalendarResponse> response = diaryService.getDiaryCalendar(command);

        return ApiResponse.onSuccess(response);
    }

    @PostMapping(consumes = MediaType.MULTIPART_FORM_DATA_VALUE)
    public ApiResponse<DiaryCreateResponse> writeDiary(@CurrentMemberId Long memberId,
                                                       @ModelAttribute @Valid DiaryCreateRequest request) {
        DiaryCreateCommand command = request.toCommand(memberId);

        Long diaryId = diaryService.writeDiary(command);
        DiaryCreateResponse response = DiaryCreateResponse.from(diaryId);

        return ApiResponse.onSuccess(response);
    }

    @PatchMapping(value = "/{diaryId}", consumes = MediaType.MULTIPART_FORM_DATA_VALUE)
    public ApiResponse<Void> editDiary(@CurrentMemberId Long memberId,
                                       @PathVariable Long diaryId,
                                       @ModelAttribute @Valid DiaryUpdateRequest request) {
        DiaryUpdateCommand command = request.toCommand(memberId, diaryId);

        diaryService.editDiary(command);

        return ApiResponse.onSuccess(null);
    }

    @DeleteMapping("/{diaryId}")
    public ApiResponse<Void> deleteDiary(@CurrentMemberId Long memberId, @PathVariable Long diaryId) {
        diaryService.deleteDiary(memberId, diaryId );

        return ApiResponse.onSuccess(null);
    }

    @GetMapping("/me")
    public ApiResponse<PageResponse<DiaryMyResponse>> getMyDiaries(@CurrentMemberId Long memberId,
                                                                   @ModelAttribute @Valid DiaryMyRequest request) {
        DiaryMyCommand command = request.toCommand(memberId);

        PageResponse<DiaryMyResponse> response = diaryService.getMyDiaries(command);

        return ApiResponse.onSuccess(response);
    }

    @GetMapping("/attraction/{attractionId}")
    public ApiResponse<PageResponse<DiaryAttractionResponse>> getAttractionDiaries(@PathVariable Long attractionId,
                                                                                   @ModelAttribute @Valid DiaryAttractionRequest request) {
        DiaryAttractionCommand command = request.toCommand(attractionId);

        PageResponse<DiaryAttractionResponse> response = diaryService.getAttractionDiaries(command);

        return ApiResponse.onSuccess(response);
    }
}