package com.ssafy.backend.global.config;

import com.ssafy.backend.global.auth.handler.OAuth2SuccessHandler;
import com.ssafy.backend.global.auth.jwt.JwtAuthenticationFilter;
import com.ssafy.backend.global.auth.jwt.JwtTokenProvider;
import com.ssafy.backend.global.auth.service.CustomOAuth2UserService;
import lombok.RequiredArgsConstructor;

import java.util.Arrays;
import java.util.List;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.HttpStatus;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.config.annotation.web.configurers.AbstractHttpConfigurer;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.HttpStatusEntryPoint;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;
import org.springframework.web.cors.CorsConfiguration;
import org.springframework.web.cors.CorsConfigurationSource;
import org.springframework.web.cors.UrlBasedCorsConfigurationSource;

@Configuration
@EnableWebSecurity
@RequiredArgsConstructor
public class SecurityConfig {

    private final CustomOAuth2UserService customOAuth2UserService;
    private final OAuth2SuccessHandler oAuth2SuccessHandler;
    private final JwtTokenProvider jwtTokenProvider;
    
    @Value("${app.cors.allowed-origins}")
    private List<String> allowedOrigins;

    @Bean
    public SecurityFilterChain filterChain(HttpSecurity http) throws Exception {
        http
        	.cors(cors -> cors.configurationSource(corsConfigurationSource()))
            // 1. CSRF 비활성화 (JWT는 CSRF 공격으로부터 안전한 편이고, 세션을 안 써서 끔)
            .csrf(AbstractHttpConfigurer::disable)
            
            // 2. Form 로그인 & HttpBasic 비활성화 (우린 OAuth + JWT니까)
            .formLogin(AbstractHttpConfigurer::disable)
            .httpBasic(AbstractHttpConfigurer::disable)

            // 3. 세션 사용 안 함 (STATELESS 설정 중요! ⭐)
            .sessionManagement(session -> session.sessionCreationPolicy(SessionCreationPolicy.STATELESS))
            
            .exceptionHandling(exception -> exception
                .authenticationEntryPoint(new HttpStatusEntryPoint(HttpStatus.UNAUTHORIZED))
            )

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
            .addFilterBefore(
                new JwtAuthenticationFilter(jwtTokenProvider), 
                UsernamePasswordAuthenticationFilter.class
            );

        return http.build();
    }
    
    @Bean
    protected CorsConfigurationSource corsConfigurationSource() {
        CorsConfiguration configuration = new CorsConfiguration();
        
        // 프론트엔드 주소 허용
        configuration.setAllowedOrigins(allowedOrigins);
        
        // 허용할 HTTP 메서드
        configuration.setAllowedMethods(Arrays.asList("GET", "POST", "PUT", "DELETE", "PATCH", "OPTIONS"));
        
        // 모든 헤더 허용 (특히 Authorization 헤더가 중요)
        configuration.setAllowedHeaders(Arrays.asList("*"));
        
        // 쿠키나 인증 정보를 포함한 요청 허용 (true로 설정 시 AllowedOrigins에 * 사용 불가)
        configuration.setAllowCredentials(true);
        
        UrlBasedCorsConfigurationSource source = new UrlBasedCorsConfigurationSource();
        source.registerCorsConfiguration("/**", configuration);
        return source;
    }
}