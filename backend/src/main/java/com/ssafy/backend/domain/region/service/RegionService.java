package com.ssafy.backend.domain.region.service;

import com.ssafy.backend.domain.region.repository.GugunRepository;
import com.ssafy.backend.domain.region.repository.SidoRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@RequiredArgsConstructor
@Service
public class RegionService {
    private final SidoRepository sidoRepository;
    private final GugunRepository gugunRepository;

    public Long getSidoIdByCode(int sidoCode) {
        return sidoRepository.findByCode(sidoCode)
                .map(sido -> sido.getId())
                .orElse(null);
    }

    public Long getGugunIdByCodes(int sidoCode, int gugunCode) {
        return gugunRepository.findBySidoCodeAndGugunCode(sidoCode, gugunCode)
                .map(gugun -> gugun.getId())
                .orElse(null);
    }
}