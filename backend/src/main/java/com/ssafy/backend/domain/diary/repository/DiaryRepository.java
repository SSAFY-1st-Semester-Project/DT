package com.ssafy.backend.domain.diary.repository;

import com.ssafy.backend.domain.diary.controller.dto.response.DiaryAttractionResponse;
import com.ssafy.backend.domain.diary.controller.dto.response.DiaryCalendarResponse;
import com.ssafy.backend.domain.diary.controller.dto.response.DiaryLatestResponse;
import com.ssafy.backend.domain.diary.controller.dto.response.DiaryMyResponse;
import com.ssafy.backend.domain.diary.entity.Diary;
import com.ssafy.backend.domain.diary.service.dto.request.DiaryCalendarCommand;
import org.apache.ibatis.annotations.Mapper;

import java.time.LocalDate;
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
    List<DiaryMyResponse> findMyDiariesWithPaging(Long memberId, LocalDate date, int size, int offset);
    int countMyDiaries(Long memberId, LocalDate date);
    List<DiaryAttractionResponse>  findAttractionDiariesWithPaging(Long diaryId, Long attractionId, int size, int offset);
    int countAttractionDiaries(Long diaryId, Long attractionId);
}