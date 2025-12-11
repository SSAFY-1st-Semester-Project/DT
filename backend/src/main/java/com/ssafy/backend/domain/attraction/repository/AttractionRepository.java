package com.ssafy.backend.domain.attraction.repository;

import com.ssafy.backend.domain.attraction.controller.dto.item.AttractionSearchItem;
import com.ssafy.backend.domain.attraction.controller.dto.response.AttractionPopularResponse;
import com.ssafy.backend.domain.attraction.entity.Attraction;
import com.ssafy.backend.domain.attraction.service.dto.request.AttractionSearchPageCommand;
import com.ssafy.backend.domain.attraction.service.dto.response.AttractionDetail;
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
    List<AttractionPopularResponse> findTopNByBookmarkCount(int limit);
    List<AttractionPopularResponse> findRecentAttractions(int limit);
}