package io.github.jinb7.gamecuration.domain.auth.service;

import io.github.jinb7.gamecuration.domain.auth.mapper.RefreshTokenMapper;
import io.github.jinb7.gamecuration.domain.auth.model.RefreshToken;
import io.github.jinb7.gamecuration.global.config.JwtProperties;
import io.github.jinb7.gamecuration.global.exception.BusinessException;
import io.github.jinb7.gamecuration.global.exception.ErrorCode;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.security.SecureRandom;
import java.time.OffsetDateTime;
import java.util.Base64;
import java.util.HexFormat;

@Service
@RequiredArgsConstructor
public class RefreshTokenService {

    private static final int TOKEN_BYTES = 32;
    private static final SecureRandom SECURE_RANDOM = new SecureRandom();

    private final RefreshTokenMapper refreshTokenMapper;
    private final JwtProperties jwtProperties;

    // 로그인 성공 시: 새 토큰을 저장하고 원본 토큰 반환
    public String createRefreshToken(Long memberId) {
        String token = generateToken();
        OffsetDateTime expiresAt = OffsetDateTime.now().plus(jwtProperties.refreshTokenExpiration());

        // DB에는 해시만 저장
        refreshTokenMapper.insert(RefreshToken.create(memberId, hash(token), expiresAt));

        return token;
    }

    // 재발급 시: 기존 토큰을 새 토큰으로 교체
    public RotatedToken rotate(String token) {
        String oldTokenHash = hash(token);
        RefreshToken saved = refreshTokenMapper.findByTokenHash(oldTokenHash)
                .orElseThrow(() -> new BusinessException(ErrorCode.INVALID_REFRESH_TOKEN));

        String newToken = generateToken();
        OffsetDateTime expiresAt = OffsetDateTime.now().plus(jwtProperties.refreshTokenExpiration());

        // 0이면 만료됐거나 다른 요청이 먼저 교체한 토큰
        int updated = refreshTokenMapper.updateToken(oldTokenHash, hash(newToken), expiresAt);
        if (updated == 0) {
            throw new BusinessException(ErrorCode.INVALID_REFRESH_TOKEN);
        }

        return new RotatedToken(saved.getMemberId(), newToken);
    }

    // 로그아웃 시: 해당 기기의 토큰만 삭제
    public void revoke(String token) {
        refreshTokenMapper.deleteByTokenHash(hash(token));
    }

    // 쿠키에 담을 랜덤 토큰 생성
    private String generateToken() {
        byte[] bytes = new byte[TOKEN_BYTES];
        SECURE_RANDOM.nextBytes(bytes);
        return Base64.getUrlEncoder().withoutPadding().encodeToString(bytes);
    }

    // DB 저장·조회용 SHA-256 해시 (64자)
    private String hash(String token) {
        try {
            byte[] digest = MessageDigest.getInstance("SHA-256").digest(token.getBytes(StandardCharsets.UTF_8));
            return HexFormat.of().formatHex(digest);
        } catch (NoSuchAlgorithmException e) {
            throw new IllegalStateException("SHA-256을 사용할 수 없습니다.", e);
        }
    }

    // rotate 결과: 새 access token 발급에 쓸 memberId와 새 refresh token
    public record RotatedToken(Long memberId, String refreshToken) {
    }
}
