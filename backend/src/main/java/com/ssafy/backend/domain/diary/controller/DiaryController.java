package com.ssafy.backend.domain.diary.controller;

import com.ssafy.backend.domain.diary.controller.dto.response.DiaryLatestResponse;
import com.ssafy.backend.domain.diary.service.DiaryService;
import com.ssafy.backend.global.response.ApiResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RequiredArgsConstructor
@RestController
@RequestMapping("/api/v1/diary")
public class DiaryController {
    private final DiaryService diaryService;

    @GetMapping("/latest")
    public ApiResponse<List<DiaryLatestResponse>> getLatestPublicDiaries() {
        List<DiaryLatestResponse> response = diaryService.getLatestPublicDiaries();

        return ApiResponse.onSuccess(response);
    }
}
