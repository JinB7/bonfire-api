package io.github.jinb7.gamecuration.domain.auth.controller;

import io.github.jinb7.gamecuration.domain.auth.jwt.JwtTokenProvider;
import io.github.jinb7.gamecuration.domain.auth.jwt.TokenCookieProvider;
import io.github.jinb7.gamecuration.domain.auth.service.RefreshTokenService;
import io.github.jinb7.gamecuration.global.common.ApiResponse;
import io.github.jinb7.gamecuration.global.exception.BusinessException;
import io.github.jinb7.gamecuration.global.exception.ErrorCode;
import jakarta.servlet.http.HttpServletResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.CookieValue;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/auth")
@RequiredArgsConstructor
public class AuthController {

    private final RefreshTokenService refreshTokenService;
    private final JwtTokenProvider jwtTokenProvider;
    private final TokenCookieProvider tokenCookieProvider;

    // access token 만료 시: 토큰 2개를 새로 발급해 쿠키 교체
    @PostMapping("/refresh")
    public ApiResponse<Void> refresh(
            @CookieValue(name = TokenCookieProvider.REFRESH_TOKEN_COOKIE, required = false) String refreshToken,
            HttpServletResponse response) {
        try {
            // 쿠키가 없거나 만료돼 브라우저가 지운 경우
            if (refreshToken == null) {
                throw new BusinessException(ErrorCode.INVALID_REFRESH_TOKEN);
            }

            RefreshTokenService.RotatedToken rotatedToken = refreshTokenService.rotate(refreshToken);
            String accessToken = jwtTokenProvider.createAccessToken(rotatedToken.memberId());
            tokenCookieProvider.addTokenCookies(response, accessToken, rotatedToken.refreshToken());

            return ApiResponse.ok(null);
        } catch (BusinessException e) {
            // 만료된 토큰이 계속 전송되지 않도록 쿠키 삭제
            tokenCookieProvider.deleteAccessTokenCookie(response);
            throw e;
        }
    }

    // 로그아웃: 현재 기기의 refresh token을 삭제하고 쿠키 제거
    @PostMapping("/logout")
    public ApiResponse<Void> logout(
            @CookieValue(name = TokenCookieProvider.REFRESH_TOKEN_COOKIE, required = false) String refreshToken,
            HttpServletResponse response) {
        if (refreshToken != null) {
            refreshTokenService.revoke(refreshToken);
        }
        tokenCookieProvider.deleteTokenCookies(response);

        return ApiResponse.ok(null);
    }
}
