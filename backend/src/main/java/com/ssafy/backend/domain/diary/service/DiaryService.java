package com.ssafy.backend.domain.diary.service;

import com.ssafy.backend.domain.diary.controller.dto.response.DiaryLatestResponse;
import com.ssafy.backend.domain.diary.repository.DiaryRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@RequiredArgsConstructor
@Service
public class DiaryService {
    private final DiaryRepository diaryRepository;

    @Transactional(readOnly = true)
    public List<DiaryLatestResponse> getLatestPublicDiaries() {
        int limit = 10;

        return diaryRepository.findLatestPublicDiaries(limit);
    }
}
