package com.ssafy.backend.domain.member.dto;

import com.ssafy.backend.domain.member.Role;
import com.ssafy.backend.domain.member.entity.Member;

public record MemberLoginResponse(Long id, String name, Role role) {
    public static MemberLoginResponse from(Member member) {
        return new MemberLoginResponse(
                member.getId(),
                member.getName(),
                member.getRole()
        );
    }
}