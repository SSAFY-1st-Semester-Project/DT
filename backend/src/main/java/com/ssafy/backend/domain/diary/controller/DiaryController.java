package com.ssafy.backend.domain.diary.controller;

import com.ssafy.backend.domain.diary.controller.dto.request.DiaryCalendarRequest;
import com.ssafy.backend.domain.diary.controller.dto.response.DiaryCalendarResponse;
import com.ssafy.backend.domain.diary.controller.dto.response.DiaryLatestResponse;
import com.ssafy.backend.domain.diary.service.DiaryService;
import com.ssafy.backend.domain.diary.service.dto.request.DiaryCalendarCommand;
import com.ssafy.backend.global.annotation.CurrentMemberId;
import com.ssafy.backend.global.response.ApiResponse;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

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
}