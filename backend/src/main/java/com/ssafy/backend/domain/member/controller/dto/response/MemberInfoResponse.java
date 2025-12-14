package com.ssafy.backend.domain.member.controller.dto.response;

import com.ssafy.backend.domain.member.entity.Member;

public record MemberInfoResponse(
        Long id,
        String name,
        String role,
        String profileImageUrl
) {
    public static MemberInfoResponse of(Member member, String profileImageUrl) {
        return new MemberInfoResponse(
                member.getId(),
                member.getName(),
                member.getRole().name(),
                profileImageUrl
        );
    }
}