package com.ssafy.backend.domain.attraction.repository;

import com.ssafy.backend.domain.attraction.entity.Attraction;
import org.apache.ibatis.annotations.Mapper;

@Mapper
public interface AttractionRepository {
    void save(Attraction attraction);
    void softDelete(Long memberId, Long attractionId);
}