package com.ssafy.backend.domain.member.controller;

import com.ssafy.backend.domain.member.dto.MemberLoginResponse;
import com.ssafy.backend.domain.member.service.MemberService;
import com.ssafy.backend.global.annotation.CurrentMemberId;
import com.ssafy.backend.global.response.ApiResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RequiredArgsConstructor
@RestController
@RequestMapping("/api/v1/member")
public class MemberController {
    private final MemberService memberService;
    
    @GetMapping("/me")
    public ApiResponse<MemberLoginResponse> getMe(@CurrentMemberId Long memberId) {
        MemberLoginResponse response = memberService.getMemberInfo(memberId);
        
        return ApiResponse.onSuccess(response);
    }
}
