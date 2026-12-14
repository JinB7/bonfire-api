package io.github.jinb7.gamecuration.domain.auth.oauth2;

import lombok.Getter;
import org.springframework.security.oauth2.core.user.DefaultOAuth2User;
import org.springframework.security.oauth2.core.user.OAuth2User;

@Getter
public class CustomOAuth2User extends DefaultOAuth2User {

    private final Long memberId;

    public CustomOAuth2User(OAuth2User user, Long memberId) {
        // "id": 카카오 응답에서 회원번호가 담긴 키
        super(user.getAuthorities(), user.getAttributes(), "id");
        this.memberId = memberId;
    }
}
