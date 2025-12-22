package com.ssafy.backend.domain.region.repository;

import org.apache.ibatis.annotations.Mapper;

@Mapper
public interface RegionRepository {
    Long findSidoIdByCode(int sidoCode);
    Long findGugunIdByCodes(int sidoCode, int gugunCode);
}
