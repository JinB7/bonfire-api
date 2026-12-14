package io.github.jinb7.gamecuration.domain.auth.oauth2;

import io.github.jinb7.gamecuration.domain.auth.service.RefreshTokenService;
import io.github.jinb7.gamecuration.domain.auth.jwt.JwtTokenProvider;
import io.github.jinb7.gamecuration.domain.auth.jwt.TokenCookieProvider;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.security.core.Authentication;
import org.springframework.security.web.authentication.SimpleUrlAuthenticationSuccessHandler;
import org.springframework.stereotype.Component;

import java.io.IOException;

// 카카오 로그인 성공 시 토큰 쿠키 2개를 심고 프론트로 redirect
@Component
public class OAuth2SuccessHandler extends SimpleUrlAuthenticationSuccessHandler {

    private final JwtTokenProvider jwtTokenProvider;
    private final RefreshTokenService refreshTokenService;
    private final TokenCookieProvider tokenCookieProvider;
    private final String frontendUrl;

    public OAuth2SuccessHandler(JwtTokenProvider jwtTokenProvider,
                                RefreshTokenService refreshTokenService,
                                TokenCookieProvider tokenCookieProvider,
                                @Value("${app.frontend-url}") String frontendUrl) {
        this.jwtTokenProvider = jwtTokenProvider;
        this.refreshTokenService = refreshTokenService;
        this.tokenCookieProvider = tokenCookieProvider;
        this.frontendUrl = frontendUrl;
    }

    @Override
    public void onAuthenticationSuccess(HttpServletRequest request, HttpServletResponse response,
                                        Authentication authentication) throws IOException {
        // CustomOAuth2UserService.loadUser()가 반환한 객체
        CustomOAuth2User user = (CustomOAuth2User) authentication.getPrincipal();
        Long memberId = user.getMemberId();

        String accessToken = jwtTokenProvider.createAccessToken(memberId);
        String refreshToken = refreshTokenService.createRefreshToken(memberId);

        tokenCookieProvider.addTokenCookies(response, accessToken, refreshToken);
        getRedirectStrategy().sendRedirect(request, response, frontendUrl);
    }
}
