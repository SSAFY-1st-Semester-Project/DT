package com.ssafy.backend.global.auth.handler;

import com.ssafy.backend.domain.member.entity.Member;
import com.ssafy.backend.domain.member.repository.MemberRepository;
import com.ssafy.backend.global.auth.jwt.JwtTokenProvider;

import jakarta.servlet.http.Cookie;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.oauth2.core.user.OAuth2User;
import org.springframework.security.web.authentication.SimpleUrlAuthenticationSuccessHandler;
import org.springframework.stereotype.Component;
import org.springframework.web.util.UriComponentsBuilder;

import java.io.IOException;

@Slf4j
@Component
@RequiredArgsConstructor
public class OAuth2SuccessHandler extends SimpleUrlAuthenticationSuccessHandler {
    private final JwtTokenProvider jwtTokenProvider;
    private final MemberRepository memberRepository;
    
    @Value("${app.frontend.url}")
    private String frontendUrl;
    @Value("${app.cookie.domain:#{null}}")
    private String cookieDomain;

    @Override
    public void onAuthenticationSuccess(HttpServletRequest request, HttpServletResponse response,
                                        Authentication authentication) throws IOException {
        
        // 1. 로그인 된 사용자 정보 꺼내기
        OAuth2User oAuth2User = (OAuth2User) authentication.getPrincipal();
        
        // 2. 토큰 생성에 필요한 데이터 추출
        // CustomOAuth2UserService에서 setAttribute한 값들을 꺼낼 수 있어.
        // 우리는 providerId(sub)를 식별자로 쓰고 있으니 그걸 가져오자.
        // 주의: 구글은 "sub", 네이버는 "id", 카카오는 "id" 등 다름.
        // 하지만 우리는 CustomOAuth2UserService에서 "sub" (구글 기준) 등을 nameAttributeKey로 지정했기에 getName()으로 통일 가능
        String providerId = oAuth2User.getName();

        // Provider ID로 사용자 ID (PK) 조회
        Member member = memberRepository.findByProviderId(providerId)
                .orElseThrow(() -> new RuntimeException("사용자가 로그인 됐는데 DB에 없음 (??)"));

        String memberIdString = String.valueOf(member.getId());
        
        // 권한 추출 (ROLE_USER)
        String role = oAuth2User.getAuthorities().iterator().next().getAuthority();

        // 3. JWT Access Token 발급
        String accessToken = jwtTokenProvider.createAccessToken(memberIdString, role);
        log.info("로그인 성공! 토큰 발급 완료: {}", accessToken);
        
        Cookie tokenCookie = new Cookie("accessToken", accessToken);
        tokenCookie.setPath("/");
        tokenCookie.setHttpOnly(false);
        tokenCookie.setMaxAge(60);

        if (cookieDomain != null) {
            tokenCookie.setDomain(cookieDomain);
        }
        response.addCookie(tokenCookie);

        // 4. 프론트엔드로 리다이렉트 할 URL 생성 (쿼리 파라미터에 토큰 실어서)
        String targetUrl = UriComponentsBuilder.fromUriString(frontendUrl)
                .path("/auth/callback")
                .build().toUriString();

        // 5. 리다이렉트 수행
        getRedirectStrategy().sendRedirect(request, response, targetUrl);
    }
}