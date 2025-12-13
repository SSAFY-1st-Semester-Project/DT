package com.ssafy.backend.domain.diary.service;

import com.ssafy.backend.domain.diary.controller.dto.response.DiaryAttractionResponse;
import com.ssafy.backend.domain.diary.controller.dto.response.DiaryCalendarResponse;
import com.ssafy.backend.domain.diary.controller.dto.response.DiaryLatestResponse;
import com.ssafy.backend.domain.diary.controller.dto.response.DiaryMyResponse;
import com.ssafy.backend.domain.diary.entity.Diary;
import com.ssafy.backend.domain.diary.exception.DiaryForbiddenException;
import com.ssafy.backend.domain.diary.exception.NotFoundDiaryException;
import com.ssafy.backend.domain.diary.repository.DiaryRepository;
import com.ssafy.backend.domain.diary.service.dto.request.*;
import com.ssafy.backend.global.response.PageResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;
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

    @Transactional
    public void editDiary(DiaryUpdateCommand command) {
        Long diaryId = command.diaryId();
        Diary existingDiary = diaryRepository.findById(diaryId)
                .orElseThrow(NotFoundDiaryException::new);

        if (!existingDiary.getMemberId().equals(command.memberId())) {
            throw new DiaryForbiddenException();
        }

        String photoUrl = existingDiary.getPhoto();

        if (command.photo() != null) {
            // 추후에 AWS S3를 사용하여 URL 반환하도록 변경 필요
            photoUrl = "https://picsum.photos/" + (int) (200 + Math.random() * 10);
        }

        Diary updateDiary = Diary.builder()
                .id(command.diaryId())
                .memberId(command.memberId())
                .attractionId(command.attractionId())
                .photo(photoUrl)
                .content(command.content())
                .visitDate(command.visitDate())
                .isPublic(command.isPublic())
                .build();

        diaryRepository.update(updateDiary);
    }

    @Transactional
    public void deleteDiary(Long memberId, Long diaryId) {
        Diary existingDiary = diaryRepository.findById(diaryId)
                .orElseThrow(NotFoundDiaryException::new);

        if (!existingDiary.getMemberId().equals(memberId)) {
            throw new DiaryForbiddenException();
        }

        diaryRepository.softDelete(memberId, diaryId);
    }

    public PageResponse<DiaryMyResponse> getMyDiaries(DiaryMyCommand command) {
        Long memberId = command.memberId();
        LocalDate date = command.date();
        int page = command.page();
        int size = command.size();
        int offset = (page - 1) * size;

        List<DiaryMyResponse> content = diaryRepository.findMyDiariesWithPaging(memberId, date, size, offset);
        int totalElements = diaryRepository.countMyDiaries(memberId, date);

        return PageResponse.of(content, page, size, totalElements);
    }

    @Transactional(readOnly = true)
    public PageResponse<DiaryAttractionResponse> getAttractionDiaries(DiaryAttractionCommand command) {
        Long attractionId = command.attractionId();
        int page = command.page();
        int size = command.size();
        int offset = (command.page() - 1) * size;

        List<DiaryAttractionResponse> content = diaryRepository.findAttractionDiariesWithPaging(attractionId, size, offset);

        int totalElements = diaryRepository.countAttractionDiaries(attractionId);

        return PageResponse.of(content, page, size, totalElements);
    }
}
