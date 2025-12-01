package com.ssafy.backend.domain.member.dto;

import com.ssafy.backend.domain.member.Role;
import com.ssafy.backend.domain.member.entity.Member;
import lombok.Builder;
import lombok.Getter;

@Getter
@Builder
public class MemberLoginResponse {
    private Long id;
    private String name;
    private Role role;

    public static MemberLoginResponse from(Member member) {
        return MemberLoginResponse.builder()
                .id(member.getId())
                .name(member.getName())
                .role(member.getRole())
                .build();
    }
}