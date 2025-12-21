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
import com.ssafy.backend.global.util.file.ImageStorage;
import com.ssafy.backend.global.util.file.ImageTarget;
import com.ssafy.backend.global.util.file.ImageUtils;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.multipart.MultipartFile;

import java.time.LocalDate;
import java.util.List;

@RequiredArgsConstructor
@Service
public class DiaryService {
    private final DiaryRepository diaryRepository;
    private final ImageStorage imageStorage;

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
        String photoUrl = null;

        // 파일이 있을 경우
        if (hasFile(command.photo())) {
            String filename = ImageUtils.generateUniqueFilename();

            imageStorage.save(filename, command.photo(), ImageTarget.DIARY);

            photoUrl = imageStorage.getImageUrl(
                    ImageTarget.DIARY,
                    filename,
                    System.currentTimeMillis()
            );
        }

        Diary diary = command.toEntity(photoUrl);
        diaryRepository.save(diary);

        return diary.getId();
    }

    @Transactional
    public void editDiary(DiaryUpdateCommand command) {
        Diary existingDiary = findDiaryByIdOrThrow(command.diaryId());

        if (!existingDiary.getMemberId().equals(command.memberId())) {
            throw new DiaryForbiddenException();
        }

        String photoUrl = existingDiary.getPhoto();

        // 새 파일이 들어오면 교체
        if (hasFile(command.photo())) {
            String filename = ImageUtils.generateUniqueFilename();

            imageStorage.save(filename, command.photo(), ImageTarget.DIARY);

            photoUrl = imageStorage.getImageUrl(
                    ImageTarget.DIARY,
                    filename,
                    System.currentTimeMillis()
            );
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
        Long diaryId = command.diaryId();
        Long attractionId = command.attractionId();
        int page = command.page();
        int size = command.size();
        int offset = (page - 1) * size;

        // [변경] Repository 호출 시 diaryId 전달
        List<DiaryAttractionResponse> content = diaryRepository.findAttractionDiariesWithPaging(diaryId, attractionId, size, offset);

        int totalElements = diaryRepository.countAttractionDiaries(diaryId, attractionId);

        return PageResponse.of(content, page, size, totalElements);
    }

    private Diary findDiaryByIdOrThrow(Long id) {
        return diaryRepository.findById(id)
                .orElseThrow(NotFoundDiaryException::new);
    }

    private boolean hasFile(MultipartFile file) {
        return file != null && !file.isEmpty();
    }
}
