package com.ssafy.backend.domain.member.controller.dto.request;

import com.ssafy.backend.global.annotation.ValidProfileImage;
import jakarta.validation.constraints.NotBlank;
import org.springframework.web.multipart.MultipartFile;

public record MemberUpdateRequest(
        @NotBlank(message = "이름은 비어있을 수 없습니다.")
        String name,

        @ValidProfileImage
        MultipartFile profileImage
) {
}