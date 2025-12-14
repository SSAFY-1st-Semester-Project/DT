package com.ssafy.backend.domain.member.service;

import com.ssafy.backend.domain.member.controller.dto.request.MemberUpdateRequest;
import com.ssafy.backend.domain.member.controller.dto.response.MemberInfoResponse;
import com.ssafy.backend.domain.member.entity.Member;
import com.ssafy.backend.domain.member.exception.NotFoundMemberException;
import com.ssafy.backend.domain.member.repository.MemberRepository;
import com.ssafy.backend.global.config.FileProperties;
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
    private final FileProperties fileProperties;

    @Transactional
    public void save(Member m) {
        memberRepository.save(m);
    }

    // 내 정보 조회
    @Transactional(readOnly = true)
    public MemberInfoResponse getMemberInfo(Long memberId) {
        Member member = findMemberByIdOrThrow(memberId);

        long timestamp = (member.getUpdatedAt() != null)
                ? member.getUpdatedAt().toEpochSecond(ZoneOffset.UTC)
                : 0;

        String imageUrl = ImageUtils.generateProfileUrl(fileProperties.baseUrl(), member.getId(), timestamp);

        return MemberInfoResponse.of(member, imageUrl);
    }

    // 내 정보 수정 (이름 + 프로필 사진)
    @Transactional
    public MemberInfoResponse updateProfile(Long memberId, MemberUpdateRequest request) {
        Member foundMember = findMemberByIdOrThrow(memberId);

        Member member = new Member(
                foundMember.getId(),
                request.name(),
                foundMember.getProviderId(),
                foundMember.getProvider(),
                foundMember.getRole(),
                foundMember.isDeleted()
        );

        if (request.profileImage() != null && !request.profileImage().isEmpty()) {
            byte[] imageBytes = ImageUtils.convertToJpg(request.profileImage());
            String filename = memberId + "." + ImageUtils.PROFILE_EXT;
            String fullPath = ImageTarget.PROFILE.createPath(filename);
            imageStorage.save(fullPath, imageBytes);
        }

        memberRepository.update(member);

        String newUrl = ImageUtils.generateProfileUrl(
                fileProperties.baseUrl(),
                memberId,
                System.currentTimeMillis()
        );

        return MemberInfoResponse.of(member, newUrl);
    }

    // 멤버 찾기
    private Member findMemberByIdOrThrow(Long id) {
        return memberRepository.findById(id)
                .orElseThrow(NotFoundMemberException::new);
    }

    // URL 생성
    private String generateProfileImageUrl(Member member) {
        long timestamp = (member.getUpdatedAt() != null)
                ? member.getUpdatedAt().toEpochSecond(ZoneOffset.UTC) : 0;

        return fileProperties.baseUrl() + "/profile/" + member.getId() + ".jpg?v=" + timestamp;
    }
}