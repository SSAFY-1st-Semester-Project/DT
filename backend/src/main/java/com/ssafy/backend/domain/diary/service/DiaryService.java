package com.ssafy.backend.domain.diary.service;

import com.ssafy.backend.domain.diary.controller.dto.response.DiaryCalendarResponse;
import com.ssafy.backend.domain.diary.controller.dto.response.DiaryLatestResponse;
import com.ssafy.backend.domain.diary.entity.Diary;
import com.ssafy.backend.domain.diary.repository.DiaryRepository;
import com.ssafy.backend.domain.diary.service.dto.request.DiaryCalendarCommand;
import com.ssafy.backend.domain.diary.service.dto.request.DiaryCreateCommand;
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

    public List<DiaryCalendarResponse> getDiaryCalendar(DiaryCalendarCommand command) {
        return diaryRepository.findDiaryCountByYearMonth(command);
    }

    @Transactional
    public Long writeDiary(DiaryCreateCommand command) {
        // 추후에 AWS S3를 사용하여 URL 반환하도록 변경 필요
        String photoUrl = "https://picsum.photos/" + (int) (200 + Math.random() * 10);
        Diary diary = command.toEntity(photoUrl);

        diaryRepository.save(diary);

        return diary.getId();
    }
}
