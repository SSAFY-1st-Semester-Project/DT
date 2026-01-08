package com.ssafy.backend.domain.region.repository;

import com.ssafy.backend.domain.region.entity.Gugun;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.Optional;

public interface GugunRepository extends JpaRepository<Gugun, Long> {
    @Query("select g from Gugun g " +
            "join fetch g.sido s " +
            "where s.code = :sidoCode and g.code = :gugunCode")
    Optional<Gugun> findBySidoCodeAndGugunCode(
            @Param("sidoCode") int sidoCode,
            @Param("gugunCode") int gugunCode
    );
}