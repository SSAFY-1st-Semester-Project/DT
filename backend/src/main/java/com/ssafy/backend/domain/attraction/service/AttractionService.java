package com.ssafy.backend.domain.attraction.service;

import com.ssafy.backend.domain.attraction.controller.dto.item.AttractionSearchItem;
import com.ssafy.backend.domain.attraction.entity.Attraction;
import com.ssafy.backend.domain.attraction.exception.NotFoundAttractionDetailException;
import com.ssafy.backend.domain.attraction.repository.AttractionRepository;
import com.ssafy.backend.domain.attraction.service.dto.request.AttractionCreateCommand;
import com.ssafy.backend.domain.attraction.service.dto.request.AttractionSearchPageCommand;
import com.ssafy.backend.domain.attraction.service.dto.response.AttractionDetail;
import com.ssafy.backend.domain.attraction.service.dto.response.AttractionSliceResult;
import com.ssafy.backend.domain.attraction.service.dto.response.AttractionTrendInfo;
import com.ssafy.backend.global.util.file.ImageStorage;
import com.ssafy.backend.global.util.file.ImageTarget;
import com.ssafy.backend.global.util.file.ImageUtils;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.multipart.MultipartFile;

import java.util.List;

@RequiredArgsConstructor
@Service
public class AttractionService {
    private final AttractionRepository attractionRepository;
    private final ImageStorage imageStorage;

    @Transactional
    public Long registerAttraction(AttractionCreateCommand command) {
        String photoUrl = null;

        if (hasFile(command.photo())) {
            String filename = ImageUtils.generateUniqueFilename();

            imageStorage.save(filename, command.photo(), ImageTarget.ATTRACTION);

            photoUrl = imageStorage.getImageUrl(
                    ImageTarget.ATTRACTION,
                    filename,
                    System.currentTimeMillis()
            );
        }

        Attraction attraction = command.toEntity(photoUrl);
        attractionRepository.save(attraction);

        return attraction.getId();
    }

    public AttractionDetail getAttractionDetail(Long attractionId) {
        return attractionRepository.findAttractionDetail(attractionId)
                .orElseThrow(NotFoundAttractionDetailException::new);
    }

    @Transactional
    public void deleteAttraction(Long memberId, Long attractionId) {
        attractionRepository.softDelete(memberId, attractionId);
    }

    public AttractionSliceResult searchAttractions(AttractionSearchPageCommand command) {
        List<AttractionSearchItem> data = attractionRepository.findSearchList(command);

        // 1개 더 가져온 데이터를 사용하여 hasNext 판단
        boolean hasNext = false;
        if (data.size() > command.size()) {
            hasNext = true;
            data.remove(data.size() - 1);
        }

        int totalCount = attractionRepository.countSearchList(command);

        return AttractionSliceResult.of(data, hasNext, totalCount);
    }

    public List<AttractionTrendInfo> getPopularAttractions() {
        return attractionRepository.findTopNByBookmarkCount(10);
    }

    public List<AttractionTrendInfo> getRecentAttractions() {
        return attractionRepository.findRecentAttractions(10); // 10개 제한
    }

    private boolean hasFile(MultipartFile file) {
        return file != null && !file.isEmpty();
    }
}