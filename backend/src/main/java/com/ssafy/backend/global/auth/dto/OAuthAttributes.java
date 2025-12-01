package com.ssafy.backend.global.auth.dto;

import com.ssafy.backend.domain.member.Provider;
import com.ssafy.backend.domain.member.Role;
import com.ssafy.backend.domain.member.entity.Member;
import lombok.Builder;
import lombok.Getter;

import java.util.Map;

@Getter
public class OAuthAttributes {
    private Map<String, Object> attributes; // OAuth2 반환하는 유저 정보 Map
    private String nameAttributeKey;
    private String name;
    private String email;
    private Provider provider;
    private String providerId;

    @Builder
    public OAuthAttributes(Map<String, Object> attributes, String nameAttributeKey, String name, String email, Provider provider, String providerId) {
        this.attributes = attributes;
        this.nameAttributeKey = nameAttributeKey;
        this.name = name;
        this.email = email;
        this.provider = provider;
        this.providerId = providerId;
    }

    // 1. OAuth2User에서 반환하는 사용자 정보는 Map이기 때문에 값 하나하나를 변환해야 함
    public static OAuthAttributes of(String registrationId, String userNameAttributeName, Map<String, Object> attributes) {
        // 나중에 네이버, 카카오 등 추가될 때 여기서 분기 처리
        return ofGoogle(userNameAttributeName, attributes);
    }

    // 2. 구글 생성자
    private static OAuthAttributes ofGoogle(String userNameAttributeName, Map<String, Object> attributes) {
        return OAuthAttributes.builder()
                .name((String) attributes.get("name"))
                .email((String) attributes.get("email"))
                .provider(Provider.GOOGLE)
                .providerId((String) attributes.get("sub")) // 구글의 PK는 'sub'
                .attributes(attributes)
                .nameAttributeKey(userNameAttributeName)
                .build();
    }

    // 3. User 엔티티 생성 (가입할 때 호출)
    public Member toEntity() {
        return Member.builder()
                .name(name)
                .provider(provider)
                .providerId(providerId)
                .role(Role.USER) // 가입 시 기본 권한 USER
                .isDeleted(false)
                .build();
    }
}