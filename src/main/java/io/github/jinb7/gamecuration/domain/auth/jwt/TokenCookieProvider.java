package io.github.jinb7.gamecuration.domain.auth.jwt;

import io.github.jinb7.gamecuration.global.config.JwtProperties;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpHeaders;
import org.springframework.http.ResponseCookie;
import org.springframework.stereotype.Component;

import java.time.Duration;

// 토큰 쿠키 심기·지우기 (로그인, 재발급, 로그아웃에서 공통 사용)
@Component
public class TokenCookieProvider {

    public static final String ACCESS_TOKEN_COOKIE = "access_token";
    public static final String REFRESH_TOKEN_COOKIE = "refresh_token";

    private static final String ACCESS_TOKEN_PATH = "/";
    // refresh token은 재발급·로그아웃 요청에만 전송
    private static final String REFRESH_TOKEN_PATH = "/api/auth";

    private final JwtProperties jwtProperties;
    private final boolean cookieSecure;

    public TokenCookieProvider(JwtProperties jwtProperties,
                               @Value("${app.cookie-secure}") boolean cookieSecure) {
        this.jwtProperties = jwtProperties;
        this.cookieSecure = cookieSecure;
    }

    // 로그인·재발급 시: 토큰 쿠키 2개 심기
    public void addTokenCookies(HttpServletResponse response, String accessToken, String refreshToken) {
        // 만료된 토큰도 서버로 보내야 401 → 재발급이 되므로 쿠키는 refresh token만큼 유지
        addCookie(response, ACCESS_TOKEN_COOKIE, accessToken, ACCESS_TOKEN_PATH, jwtProperties.refreshTokenExpiration());
        addCookie(response, REFRESH_TOKEN_COOKIE, refreshToken, REFRESH_TOKEN_PATH, jwtProperties.refreshTokenExpiration());
    }

    // 로그아웃 시: maxAge 0으로 다시 보내 브라우저가 삭제하게 함
    public void deleteTokenCookies(HttpServletResponse response) {
        addCookie(response, ACCESS_TOKEN_COOKIE, "", ACCESS_TOKEN_PATH, Duration.ZERO);
        addCookie(response, REFRESH_TOKEN_COOKIE, "", REFRESH_TOKEN_PATH, Duration.ZERO);
    }

    // 재발급 실패 시: refresh token은 다른 탭이 새로 받은 것일 수 있어 남겨둠
    public void deleteAccessTokenCookie(HttpServletResponse response) {
        addCookie(response, ACCESS_TOKEN_COOKIE, "", ACCESS_TOKEN_PATH, Duration.ZERO);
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
