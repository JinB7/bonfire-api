package io.github.jinb7.gamecuration.domain.auth.oauth2;

import io.github.jinb7.gamecuration.domain.auth.service.RefreshTokenService;
import io.github.jinb7.gamecuration.global.config.JwtProperties;
import io.github.jinb7.gamecuration.domain.auth.jwt.JwtTokenProvider;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpHeaders;
import org.springframework.http.ResponseCookie;
import org.springframework.security.core.Authentication;
import org.springframework.security.web.authentication.SimpleUrlAuthenticationSuccessHandler;
import org.springframework.stereotype.Component;

import java.io.IOException;
import java.time.Duration;

// 카카오 로그인 성공 시 토큰 쿠키 2개를 심고 프론트로 redirect
@Component
public class OAuth2SuccessHandler extends SimpleUrlAuthenticationSuccessHandler {

    private final JwtTokenProvider jwtTokenProvider;
    private final RefreshTokenService refreshTokenService;
    private final JwtProperties jwtProperties;
    private final String frontendUrl;
    private final boolean cookieSecure;

    public OAuth2SuccessHandler(JwtTokenProvider jwtTokenProvider,
                                RefreshTokenService refreshTokenService,
                                JwtProperties jwtProperties,
                                @Value("${app.frontend-url}") String frontendUrl,
                                @Value("${app.cookie-secure}") boolean cookieSecure) {
        this.jwtTokenProvider = jwtTokenProvider;
        this.refreshTokenService = refreshTokenService;
        this.jwtProperties = jwtProperties;
        this.frontendUrl = frontendUrl;
        this.cookieSecure = cookieSecure;
    }

    @Override
    public void onAuthenticationSuccess(HttpServletRequest request, HttpServletResponse response,
                                        Authentication authentication) throws IOException {
        // CustomOAuth2UserService.loadUser()가 반환한 객체
        CustomOAuth2User user = (CustomOAuth2User) authentication.getPrincipal();
        Long memberId = user.getMemberId();

        String accessToken = jwtTokenProvider.createAccessToken(memberId);
        String refreshToken = refreshTokenService.createRefreshToken(memberId);

        // refresh token은 재발급·로그아웃 요청(/api/auth)에만 전송
        addCookie(response, "access_token", accessToken, "/", jwtProperties.accessTokenExpiration());
        addCookie(response, "refresh_token", refreshToken, "/api/auth", jwtProperties.refreshTokenExpiration());

        getRedirectStrategy().sendRedirect(request, response, frontendUrl);
    }

    private void addCookie(HttpServletResponse response, String name, String value, String path, Duration maxAge) {
        ResponseCookie cookie = ResponseCookie.from(name, value)
                .httpOnly(true)
                .secure(cookieSecure)
                .sameSite("Lax")
                .path(path)
                .maxAge(maxAge)
                .build();
        response.addHeader(HttpHeaders.SET_COOKIE, cookie.toString());
    }
}
