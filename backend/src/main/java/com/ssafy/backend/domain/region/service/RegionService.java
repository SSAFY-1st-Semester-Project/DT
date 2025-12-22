package com.ssafy.backend.domain.region.service;

import com.ssafy.backend.domain.region.repository.RegionRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@RequiredArgsConstructor
@Service
public class RegionService {
    private final RegionRepository regionRepository;

    public Long getSidoIdByCode(int sidoCode) {
        return regionRepository.findSidoIdByCode(sidoCode);
    }

    public Long getGugunIdByCodes(int sidoCode, int gugunCode) {
        return regionRepository.findGugunIdByCodes(sidoCode, gugunCode);
    }
}
