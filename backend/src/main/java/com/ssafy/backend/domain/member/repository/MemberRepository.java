package com.ssafy.backend.domain.member.repository;

import com.ssafy.backend.domain.member.entity.Member;
import org.apache.ibatis.annotations.Mapper;

@Mapper
public interface MemberRepository {
    void save(Member m);
}
