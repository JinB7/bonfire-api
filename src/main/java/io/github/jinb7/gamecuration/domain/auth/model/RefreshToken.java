package io.github.jinb7.gamecuration.domain.auth.model;

import lombok.AccessLevel;
import lombok.Getter;
import lombok.NoArgsConstructor;

import java.time.OffsetDateTime;

@Getter
@NoArgsConstructor(access = AccessLevel.PROTECTED)
public class RefreshToken {
    private Long id;
    private Long memberId;
    private String tokenHash;
    private OffsetDateTime expiresAt;
    private OffsetDateTime createdAt;

    private RefreshToken(Long memberId, String tokenHash, OffsetDateTime expiresAt) {
        this.memberId = memberId;
        this.tokenHash = tokenHash;
        this.expiresAt = expiresAt;
    }

    public static RefreshToken create(Long memberId, String tokenHash, OffsetDateTime expiresAt) {
        return new RefreshToken(memberId, tokenHash, expiresAt);
    }

}
