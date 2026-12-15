package io.github.jinb7.gamecuration.domain.member.model;

import lombok.AccessLevel;
import lombok.Getter;
import lombok.NoArgsConstructor;

import java.time.OffsetDateTime;

@Getter
@NoArgsConstructor(access = AccessLevel.PROTECTED)
public class Member {
    private Long id;
    private String provider;
    private String providerId;
    private String email;
    private OffsetDateTime createdAt;

    private Member(String provider, String providerId, String email) {
        this.provider = provider;
        this.providerId = providerId;
        this.email = email;
    }

    public static Member create(String provider, String providerId, String email) {
        return new Member(provider, providerId, email);
    }
}
