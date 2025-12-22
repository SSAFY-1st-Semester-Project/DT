package com.ssafy.backend.domain.member.service;

import com.ssafy.backend.domain.member.controller.dto.request.MemberUpdateRequest;
import com.ssafy.backend.domain.member.controller.dto.response.MemberInfoResponse;
import com.ssafy.backend.domain.member.entity.Member;
import com.ssafy.backend.domain.member.exception.NotFoundMemberException;
import com.ssafy.backend.domain.member.repository.MemberRepository;
import com.ssafy.backend.global.util.file.ImageStorage;
import com.ssafy.backend.global.util.file.ImageTarget;
import com.ssafy.backend.global.util.file.ImageUtils;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.ZoneOffset;

@RequiredArgsConstructor
@Service
public class MemberService {
    private final MemberRepository memberRepository;
    private final ImageStorage imageStorage;

    // 내 정보 조회
    @Transactional(readOnly = true)
    public MemberInfoResponse getMemberInfo(Long memberId) {
        Member member = findMemberByIdOrThrow(memberId);

        long timestamp = (member.getUpdatedAt() != null)
                ? member.getUpdatedAt().toEpochSecond(ZoneOffset.UTC)
                : 0;

        String filename = memberId + "." + ImageUtils.IMAGE_EXT;
        String imageUrl = imageStorage.getImageUrl(ImageTarget.PROFILE, filename, timestamp);

        return MemberInfoResponse.of(member, imageUrl);
    }

    @Transactional
    public MemberInfoResponse updateProfile(Long memberId, MemberUpdateRequest request) {
        Member member = findMemberByIdOrThrow(memberId);
        member.updateProfile(request.name());

        // 파일명 규칙 정의
        String filename = memberId + "." + ImageUtils.IMAGE_EXT;

        // 이미지 저장
        if (request.profileImage() != null && !request.profileImage().isEmpty()) {
            imageStorage.save(filename, request.profileImage(), ImageTarget.PROFILE);
        }

        memberRepository.update(member);

        // URL 조회
        String newUrl = imageStorage.getImageUrl(
                ImageTarget.PROFILE,
                filename,
                System.currentTimeMillis()
        );

        return MemberInfoResponse.of(member, newUrl);
    }

    // 멤버 찾기
    private Member findMemberByIdOrThrow(Long id) {
        return memberRepository.findById(id)
                .orElseThrow(NotFoundMemberException::new);
    }
}