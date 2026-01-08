package com.ssafy.backend.domain.member.service;

import com.ssafy.backend.domain.member.Provider;
import com.ssafy.backend.domain.member.controller.dto.request.MemberUpdateRequest;
import com.ssafy.backend.domain.member.controller.dto.response.MemberInfoResponse;
import com.ssafy.backend.domain.member.entity.Member;
import com.ssafy.backend.domain.member.exception.NotFoundMemberException;
import com.ssafy.backend.domain.member.repository.MemberRepository;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.transaction.annotation.Transactional;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

@SpringBootTest
@Transactional
class MemberServiceTest {

    @Autowired
    private MemberService memberService;

    @Autowired
    private MemberRepository memberRepository;

    @Test
    void 회원_정보를_조회할_수_있다() {
        // given
        Member member = Member.builder()
                .name("홍길동")
                .providerId("google_123")
                .provider(Provider.GOOGLE)
                .build();
        Member saved = memberRepository.save(member);

        // when
        MemberInfoResponse response = memberService.getMemberInfo(saved.getId());

        // then
        assertThat(response.name()).isEqualTo("홍길동");
    }

    @Test
    void 프로필을_수정할_수_있다() {
        // given
        Member member = Member.builder()
                .name("홍길동")
                .providerId("google_123")
                .provider(Provider.GOOGLE)
                .build();
        Member saved = memberRepository.save(member);

        MemberUpdateRequest request = new MemberUpdateRequest("김철수", null);

        // when
        MemberInfoResponse response = memberService.updateProfile(saved.getId(), request);

        // then
        assertThat(response.name()).isEqualTo("김철수");
    }

    @Test
    void 탈퇴한_회원은_조회할_수_없다() {
        // given
        Member member = Member.builder()
                .name("홍길동")
                .providerId("google_123")
                .provider(Provider.GOOGLE)
                .build();
        Member saved = memberRepository.save(member);
        saved.delete();

        // when & then
        assertThatThrownBy(() -> memberService.getMemberInfo(saved.getId()))
                .isInstanceOf(NotFoundMemberException.class);
    }
}
