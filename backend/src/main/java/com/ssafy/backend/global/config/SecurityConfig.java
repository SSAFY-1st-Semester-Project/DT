package com.ssafy.backend.global.config;

import com.ssafy.backend.global.auth.handler.OAuth2SuccessHandler;
import com.ssafy.backend.global.auth.jwt.JwtAuthenticationFilter;
import com.ssafy.backend.global.auth.service.CustomOAuth2UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.config.annotation.web.configurers.AbstractHttpConfigurer;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;

@Configuration
@EnableWebSecurity
@RequiredArgsConstructor
public class SecurityConfig {

    private final CustomOAuth2UserService customOAuth2UserService;
    private final OAuth2SuccessHandler oAuth2SuccessHandler;
    private final JwtAuthenticationFilter jwtAuthenticationFilter;

    @Bean
    public SecurityFilterChain filterChain(HttpSecurity http) throws Exception {
        http
            // 1. CSRF 비활성화 (JWT는 CSRF 공격으로부터 안전한 편이고, 세션을 안 써서 끔)
            .csrf(AbstractHttpConfigurer::disable)
            
            // 2. Form 로그인 & HttpBasic 비활성화 (우린 OAuth + JWT니까)
            .formLogin(AbstractHttpConfigurer::disable)
            .httpBasic(AbstractHttpConfigurer::disable)

            // 3. 세션 사용 안 함 (STATELESS 설정 중요! ⭐)
            .sessionManagement(session -> session.sessionCreationPolicy(SessionCreationPolicy.STATELESS))

            // 4. URL별 권한 관리
            .authorizeHttpRequests(auth -> auth
                // 정적 리소스나 로그인 관련 URL은 누구나 접근 가능
                .requestMatchers("/", "/css/**", "/images/**", "/js/**", "/favicon.ico").permitAll()
                .requestMatchers("/oauth2/**", "/login/**").permitAll() 
                // 그 외 모든 요청은 인증된 사용자만 접근 가능
                .anyRequest().authenticated()
            )

            // 5. OAuth2 로그인 설정 (여기가 핵심!)
            .oauth2Login(oauth2 -> oauth2
                // 유저 정보 가져오는 엔드포인트 설정
                .userInfoEndpoint(userInfo -> userInfo.userService(customOAuth2UserService))
                // 로그인 성공 시 핸들러 설정 (여기서 토큰 발급해줌)
                .successHandler(oAuth2SuccessHandler)
            )

            // 6. JWT 필터를 ID/PW 인증 필터보다 먼저 실행되도록 등록
            .addFilterBefore(jwtAuthenticationFilter, UsernamePasswordAuthenticationFilter.class);

        return http.build();
    }
}