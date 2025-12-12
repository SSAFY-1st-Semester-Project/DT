package com.ssafy.backend.domain.diary.repository;

import com.ssafy.backend.domain.diary.controller.dto.response.DiaryCalendarResponse;
import com.ssafy.backend.domain.diary.controller.dto.response.DiaryLatestResponse;
import com.ssafy.backend.domain.diary.entity.Diary;
import com.ssafy.backend.domain.diary.service.dto.request.DiaryCalendarCommand;
import org.apache.ibatis.annotations.Mapper;

import java.util.List;

@Mapper
public interface DiaryRepository {
    List<DiaryLatestResponse> findLatestPublicDiaries(int limit);
    List<DiaryCalendarResponse> findDiaryCountByYearMonth(DiaryCalendarCommand command);
    void save(Diary diary);
}