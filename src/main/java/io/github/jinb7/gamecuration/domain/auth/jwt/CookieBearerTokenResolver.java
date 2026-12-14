package io.github.jinb7.gamecuration.domain.auth.jwt;

import jakarta.servlet.http.Cookie;
import jakarta.servlet.http.HttpServletRequest;
import org.springframework.security.oauth2.server.resource.web.BearerTokenResolver;
import org.springframework.stereotype.Component;
import org.springframework.util.StringUtils;
import org.springframework.web.util.WebUtils;

// access token을 Authorization 헤더 대신 쿠키에서 꺼냄
@Component
public class CookieBearerTokenResolver implements BearerTokenResolver {

    private static final String ACCESS_TOKEN_COOKIE = "access_token";
    private static final String AUTH_PATH = "/api/auth/";

    // null을 반환하면 토큰 없는 요청으로 처리
    @Override
    public String resolve(HttpServletRequest request) {
        // 만료된 토큰 때문에 재발급·로그아웃이 막히지 않도록 제외
        if (request.getRequestURI().startsWith(AUTH_PATH)) {
            return null;
        }

        Cookie cookie = WebUtils.getCookie(request, ACCESS_TOKEN_COOKIE);
        if (cookie == null || !StringUtils.hasText(cookie.getValue())) {
            return null;
        }
        return cookie.getValue();
    }
}
