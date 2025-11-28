package com.ssafy.backend.global.auth.service;

import com.ssafy.backend.domain.member.entity.Member;
import com.ssafy.backend.domain.member.repository.MemberRepository;
import com.ssafy.backend.global.auth.dto.OAuthAttributes;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.oauth2.client.userinfo.DefaultOAuth2UserService;
import org.springframework.security.oauth2.client.userinfo.OAuth2UserRequest;
import org.springframework.security.oauth2.client.userinfo.OAuth2UserService;
import org.springframework.security.oauth2.core.OAuth2AuthenticationException;
import org.springframework.security.oauth2.core.user.DefaultOAuth2User;
import org.springframework.security.oauth2.core.user.OAuth2User;
import org.springframework.stereotype.Service;

import java.util.Collections;

@Slf4j
@Service
@RequiredArgsConstructor
public class CustomOAuth2UserService implements OAuth2UserService<OAuth2UserRequest, OAuth2User> {

    private final MemberRepository memberRepository;

    @Override
    public OAuth2User loadUser(OAuth2UserRequest userRequest) throws OAuth2AuthenticationException {
        // 1. DefaultOAuth2UserService를 통해 소셜에서 유저 정보 가져오기
        OAuth2UserService<OAuth2UserRequest, OAuth2User> delegate = new DefaultOAuth2UserService();
        OAuth2User oAuth2User = delegate.loadUser(userRequest);

        // 2. 어떤 서비스인지(google, naver 등) 식별
        String registrationId = userRequest.getClientRegistration().getRegistrationId();
        
        // 3. OAuth2 로그인 진행 시 키가 되는 필드값 (PK) (구글은 "sub", 네이버는 "response" 등)
        String userNameAttributeName = userRequest.getClientRegistration().getProviderDetails()
                .getUserInfoEndpoint().getUserNameAttributeName();

        // 4. OAuth2UserService를 통해 가져온 OAuth2User의 attribute를 담을 클래스 (DTO)
        OAuthAttributes attributes = OAuthAttributes.of(registrationId, userNameAttributeName, oAuth2User.getAttributes());

        // 5. 로그인/회원가입 처리 (DB 저장/업데이트)
        Member member = saveOrFind(attributes);

        // 6. UserDetails와 비슷한 역할인 OAuth2User 반환 (Role Key 포함)
        return new DefaultOAuth2User(
                Collections.singleton(new SimpleGrantedAuthority(member.getRole().getKey())),
                attributes.getAttributes(),
                attributes.getNameAttributeKey());
    }

    private Member saveOrFind(OAuthAttributes attributes) {

        // 1. DB에서 이미 가입된 회원인지 확인
        Member member = memberRepository.findByProviderAndId(attributes.getProvider(), attributes.getProviderId())
                .orElse(null);

        // 2. 이미 가입된 회원이면?
        // 이름이 바뀌었든 말든 신경 쓰지 않고, 기존 정보 그대로 리턴 (Update 안 함)
        if (member != null) {
            return member;
        }

        // 3. 가입되지 않은 회원이면?
        // OAuth에서 받은 정보(이름 포함)로 새로 생성해서 저장 (Insert)
        Member newMember = attributes.toEntity();
        memberRepository.save(newMember);

        return newMember;
    }
}