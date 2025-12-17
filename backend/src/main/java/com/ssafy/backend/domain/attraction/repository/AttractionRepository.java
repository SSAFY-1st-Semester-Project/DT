package com.ssafy.backend.domain.attraction.repository;

import com.ssafy.backend.domain.attraction.controller.dto.item.AttractionSearchItem;
import com.ssafy.backend.domain.attraction.entity.Attraction;
import com.ssafy.backend.domain.attraction.service.dto.request.AttractionSearchPageCommand;
import com.ssafy.backend.domain.attraction.service.dto.response.AttractionDetail;
import com.ssafy.backend.domain.attraction.service.dto.response.AttractionTrendInfo;
import org.apache.ibatis.annotations.Mapper;

import java.util.List;
import java.util.Optional;

@Mapper
public interface AttractionRepository {
    void save(Attraction attraction);
    Optional<AttractionDetail> findAttractionDetail(Long attractionId);
    void softDelete(Long memberId, Long attractionId);
    int countSearchList(AttractionSearchPageCommand command);
    List<AttractionSearchItem> findSearchList(AttractionSearchPageCommand command);
    List<AttractionTrendInfo> findTopNByBookmarkCount(int limit);
    List<AttractionTrendInfo> findRecentAttractions(int limit);
    String findAttractionName(Long attractionId);
    Long findCurrentAttractionEmotion(Long attractionId);
    void updateAttractionEmotion(Long attractionId, Long emotionTypeId);
}