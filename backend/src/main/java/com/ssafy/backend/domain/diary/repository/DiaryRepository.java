package com.ssafy.backend.domain.diary.repository;

import com.ssafy.backend.domain.diary.controller.dto.response.DiaryCalendarResponse;
import com.ssafy.backend.domain.diary.controller.dto.response.DiaryLatestResponse;
import com.ssafy.backend.domain.diary.entity.Diary;
import com.ssafy.backend.domain.diary.service.dto.request.DiaryCalendarCommand;
import org.apache.ibatis.annotations.Mapper;

import java.util.List;
import java.util.Optional;

@Mapper
public interface DiaryRepository {
    List<DiaryLatestResponse> findLatestPublicDiaries(int limit);
    List<DiaryCalendarResponse> findDiaryCountByYearMonth(DiaryCalendarCommand command);
    void save(Diary diary);
    Optional<Diary> findById(Long diaryId);
    void update(Diary diary);

    void softDelete(Long memberId, Long diaryId);
}