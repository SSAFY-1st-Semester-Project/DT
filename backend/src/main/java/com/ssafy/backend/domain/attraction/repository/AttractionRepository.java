package com.ssafy.backend.domain.attraction.repository;

import com.ssafy.backend.domain.attraction.entity.Attraction;
import org.apache.ibatis.annotations.Mapper;

@Mapper
public interface AttractionRepository {
    public void save(Attraction attraction);
}