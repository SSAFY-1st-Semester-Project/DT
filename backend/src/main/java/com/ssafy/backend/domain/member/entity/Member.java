package com.ssafy.backend.domain.member.entity;

import com.ssafy.backend.domain.member.Provider;
import com.ssafy.backend.domain.member.Role;
import com.ssafy.backend.global.entity.BaseEntity;
import jakarta.persistence.*;
import lombok.AccessLevel;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;

@Getter
@NoArgsConstructor(access = AccessLevel.PROTECTED)
@Entity
@Table(name = "member")
public class Member extends BaseEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id", updatable = false, nullable = false)
    private Long id;

    @Column(name = "name", nullable = false, length = 255)
    private String name;

    @Column(name = "provider_id", nullable = false, length = 100)
    private String providerId;

    @Enumerated(EnumType.STRING)
    @Column(name = "provider", nullable = false, length = 20)
    private Provider provider;

    @Enumerated(EnumType.STRING)
    @Column(name = "role", nullable = false, length = 20)
    private Role role;

    @Column(name = "is_deleted", nullable = false)
    private Boolean isDeleted;

    @Builder
    public Member(String name, String providerId, Provider provider, Role role) {
        this.name = name;
        this.providerId = providerId;
        this.provider = provider;
        this.role = role != null ? role : Role.USER;
        this.isDeleted = false;
    }

    public void updateProfile(String newName) {
        this.name = newName;
    }

    public void delete() {
        this.isDeleted = true;
    }
}