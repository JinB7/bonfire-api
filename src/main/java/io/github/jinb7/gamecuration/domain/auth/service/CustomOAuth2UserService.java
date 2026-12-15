package io.github.jinb7.gamecuration.domain.auth.service;

import io.github.jinb7.gamecuration.domain.member.mapper.MemberMapper;
import io.github.jinb7.gamecuration.domain.member.model.Member;
import io.github.jinb7.gamecuration.domain.auth.oauth2.CustomOAuth2User;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.security.oauth2.client.userinfo.DefaultOAuth2UserService;
import org.springframework.security.oauth2.client.userinfo.OAuth2UserRequest;
import org.springframework.security.oauth2.core.OAuth2AuthenticationException;
import org.springframework.security.oauth2.core.user.OAuth2User;
import org.springframework.stereotype.Service;

import java.util.Map;

@Slf4j
@Service
@RequiredArgsConstructor
public class CustomOAuth2UserService extends DefaultOAuth2UserService {

    private static final String PROVIDER_KAKAO = "KAKAO";

    private final MemberMapper memberMapper;

    @Override
    public OAuth2User loadUser(OAuth2UserRequest userRequest) throws OAuth2AuthenticationException {
        // 카카오 사용자 정보 조회 (user-info-uri 호출)
        OAuth2User oAuth2User = super.loadUser(userRequest);

        // 카카오 회원번호 (동의항목 없이도 항상 내려옴)
        String providerId = oAuth2User.getName();
        String email = extractEmail(oAuth2User);

        // 회원번호로 조회하고, 없으면 가입
        Member member = memberMapper.findByProvider(PROVIDER_KAKAO, providerId)
                .orElseGet(() -> {
                    Member newMember = Member.create(PROVIDER_KAKAO, providerId, email);
                    memberMapper.insert(newMember);
                    return newMember;
                });
        log.info("카카오 로그인: memberId={}", member.getId());

        return new CustomOAuth2User(oAuth2User, member.getId());
    }

    // 미동의·미인증 이메일은 null 반환
    private String extractEmail(OAuth2User user) {
        if (!(user.getAttributes().get("kakao_account") instanceof Map<?, ?> account)) {
            return null;
        }
        boolean verified = Boolean.TRUE.equals(account.get("is_email_valid"))
                && Boolean.TRUE.equals(account.get("is_email_verified"));
        return verified ? (String) account.get("email") : null;
    }
}
