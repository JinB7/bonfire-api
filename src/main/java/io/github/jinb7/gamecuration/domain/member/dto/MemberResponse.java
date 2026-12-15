package io.github.jinb7.gamecuration.domain.member.dto;

import io.github.jinb7.gamecuration.domain.member.model.Member;

// 회원 정보 응답 (providerId는 카카오 내부 번호라 제외)
public record MemberResponse(Long id, String email) {

    public static MemberResponse from(Member member) {
        return new MemberResponse(member.getId(), member.getEmail());
    }
}
