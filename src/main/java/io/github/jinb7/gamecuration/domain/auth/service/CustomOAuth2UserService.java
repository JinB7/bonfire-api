package io.github.jinb7.gamecuration.domain.auth.service;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.security.oauth2.client.userinfo.DefaultOAuth2UserService;
import org.springframework.security.oauth2.client.userinfo.OAuth2UserRequest;
import org.springframework.security.oauth2.core.OAuth2AuthenticationException;
import org.springframework.security.oauth2.core.user.OAuth2User;
import org.springframework.stereotype.Service;

@Slf4j
@Service
@RequiredArgsConstructor
public class CustomOAuth2UserService extends DefaultOAuth2UserService {

    // TODO: 회원 테이블 생성 후 주석 해제
    // private final MemberMapper memberMapper;

    @Override
    public OAuth2User loadUser(OAuth2UserRequest userRequest) throws OAuth2AuthenticationException {
        // 카카오 사용자 정보 조회 (user-info-uri 호출)
        OAuth2User oAuth2User = super.loadUser(userRequest);

        // 카카오 회원번호 (동의항목 없이도 항상 내려옴)
        Long kakaoId = ((Number) oAuth2User.getAttributes().get("id")).longValue();
        log.info("카카오 로그인 사용자 조회: kakaoId={}", kakaoId);

        // TODO: 회원 테이블 생성 후 주석 해제 - 회원번호로 조회하고, 없으면 가입
        // Member member = memberMapper.findByKakaoId(kakaoId)
        //         .orElseGet(() -> {
        //             Member newMember = Member.create(kakaoId);
        //             memberMapper.insert(newMember);
        //             return newMember;
        //         });

        return oAuth2User;
    }
}
