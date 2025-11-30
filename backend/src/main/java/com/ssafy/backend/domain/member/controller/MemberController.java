package com.ssafy.backend.domain.member.controller;

import com.ssafy.backend.domain.member.dto.MemberLoginResponse;
import com.ssafy.backend.domain.member.entity.Member;
import com.ssafy.backend.domain.member.service.MemberService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RequiredArgsConstructor
@RestController
@RequestMapping("api/v1/member")
@Slf4j
public class MemberController {
    private final MemberService memberService;

    @PostMapping
    public void save(@RequestBody Member m) {
        memberService.save(m);
    }
    
    @GetMapping("/me")
    public ResponseEntity<MemberLoginResponse> getMe(@AuthenticationPrincipal UserDetails userDetails) {
        log.info("내 정보 조회 요청: {}", userDetails.getUsername()); // providerId가 찍힘

        MemberLoginResponse response = memberService.getMemberInfo(userDetails.getUsername());
        
        return ResponseEntity.ok(response);
    }
}
