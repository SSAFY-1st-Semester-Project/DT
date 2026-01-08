package com.ssafy.backend.domain.region.repository;

import com.ssafy.backend.domain.region.entity.Sido;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface SidoRepository extends JpaRepository<Sido, Long> {
    Optional<Sido> findByCode(int code);
}