package com.ssafy.backend.domain.region.service;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.transaction.annotation.Transactional;

import static org.assertj.core.api.Assertions.assertThat;

@SpringBootTest
@Transactional
class RegionServiceTest {

    @Autowired
    private RegionService regionService;

    @Test
    void 시도_코드로_시도_ID를_조회할_수_있다() {
        // given
        int sidoCode = 1;

        // when
        Long sidoId = regionService.getSidoIdByCode(sidoCode);

        // then
        assertThat(sidoId).isNotNull();
        assertThat(sidoId).isPositive();
    }

    @Test
    void 존재하지_않는_시도_코드는_null을_반환한다() {
        // given
        int nonExistentSidoCode = 99999;

        // when
        Long sidoId = regionService.getSidoIdByCode(nonExistentSidoCode);

        // then
        assertThat(sidoId).isNull();
    }

    @Test
    void 시도_코드와_구군_코드로_구군_ID를_조회할_수_있다() {
        // given
        int sidoCode = 1;
        int gugunCode = 1;

        // when
        Long gugunId = regionService.getGugunIdByCodes(sidoCode, gugunCode);

        // then
        assertThat(gugunId).isNotNull();
        assertThat(gugunId).isPositive();
    }

    @Test
    void 존재하지_않는_시도_코드로_구군을_조회하면_null을_반환한다() {
        // given
        int nonExistentSidoCode = 99999;
        int gugunCode = 1;

        // when
        Long gugunId = regionService.getGugunIdByCodes(nonExistentSidoCode, gugunCode);

        // then
        assertThat(gugunId).isNull();
    }

    @Test
    void 존재하지_않는_구군_코드로_구군을_조회하면_null을_반환한다() {
        // given
        int sidoCode = 1;
        int nonExistentGugunCode = 99999;

        // when
        Long gugunId = regionService.getGugunIdByCodes(sidoCode, nonExistentGugunCode);

        // then
        assertThat(gugunId).isNull();
    }
}