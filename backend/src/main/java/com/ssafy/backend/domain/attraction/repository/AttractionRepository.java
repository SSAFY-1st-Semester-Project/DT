package com.ssafy.backend.domain.attraction.repository;

import com.ssafy.backend.domain.attraction.dto.AttractionDetail;
import com.ssafy.backend.domain.attraction.entity.Attraction;
import org.apache.ibatis.annotations.Mapper;

import java.util.Optional;

@Mapper
public interface AttractionRepository {
    void save(Attraction attraction);
    Optional<AttractionDetail> findAttractionDetail(Long memberId, Long attractionId);
    void softDelete(Long memberId, Long attractionId);
}