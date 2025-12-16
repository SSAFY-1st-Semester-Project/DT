package com.ssafy.backend.domain.member.controller;

import com.ssafy.backend.domain.member.controller.dto.request.MemberUpdateRequest;
import com.ssafy.backend.domain.member.controller.dto.response.MemberInfoResponse;
import com.ssafy.backend.domain.member.service.MemberService;
import com.ssafy.backend.global.annotation.CurrentMemberId;
import com.ssafy.backend.global.response.ApiResponse;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.*;

@RequiredArgsConstructor
@RestController
@RequestMapping("/api/v1/member")
public class MemberController {
    private final MemberService memberService;
    
    @GetMapping("/me")
    public ApiResponse<MemberInfoResponse> getMe(@CurrentMemberId Long memberId) {
        MemberInfoResponse response = memberService.getMemberInfo(memberId);
        
        return ApiResponse.onSuccess(response);
    }

    @PatchMapping(value = "/me", consumes = MediaType.MULTIPART_FORM_DATA_VALUE)
    public ApiResponse<MemberInfoResponse> updateProfile(
            @CurrentMemberId Long memberId,
            @Valid @ModelAttribute MemberUpdateRequest request
    ) {
        MemberInfoResponse response = memberService.updateProfile(memberId, request);
        return ApiResponse.onSuccess(response);
    }
}
