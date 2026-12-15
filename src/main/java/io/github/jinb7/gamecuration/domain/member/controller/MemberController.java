package io.github.jinb7.gamecuration.domain.member.controller;

import io.github.jinb7.gamecuration.domain.member.dto.MemberResponse;
import io.github.jinb7.gamecuration.domain.member.service.MemberService;
import io.github.jinb7.gamecuration.global.common.ApiResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.oauth2.jwt.Jwt;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/v1/members")
@RequiredArgsConstructor
public class MemberController {

    private final MemberService memberService;

    // 로그인한 회원 정보 조회 (토큰의 sub = memberId)
    @GetMapping("/me")
    public ApiResponse<MemberResponse> getMyInfo(@AuthenticationPrincipal Jwt jwt) {
        Long memberId = Long.valueOf(jwt.getSubject());
        return ApiResponse.ok(memberService.getMember(memberId));
    }
}
