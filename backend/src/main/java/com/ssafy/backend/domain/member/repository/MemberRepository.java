package com.ssafy.backend.domain.member.repository;

import com.ssafy.backend.domain.member.Provider;
import com.ssafy.backend.domain.member.entity.Member;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.Optional;

@Mapper
public interface MemberRepository {
    Optional<Member> findByProviderAndId(@Param("provider") Provider privider, @Param("providerId") String providerId);
    void save(Member member);
    void update(Member member);
    Optional<Member> findById(Long id);
}
