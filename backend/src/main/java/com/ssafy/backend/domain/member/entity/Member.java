package com.ssafy.backend.domain.member.entity;

import com.ssafy.backend.domain.member.Provider;
import com.ssafy.backend.domain.member.Role;
import com.ssafy.backend.global.entity.BaseEntity;
import lombok.Getter;
import lombok.NoArgsConstructor;

@Getter
@NoArgsConstructor
public class Member extends BaseEntity {
    private Long id;
    private String name;
    private String ProviderId;
    private Provider provider;
    private Role role;
    private int age;
}