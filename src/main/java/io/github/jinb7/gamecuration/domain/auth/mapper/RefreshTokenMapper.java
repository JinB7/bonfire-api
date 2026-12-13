package io.github.jinb7.gamecuration.domain.auth.mapper;

import io.github.jinb7.gamecuration.domain.auth.model.RefreshToken;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.time.OffsetDateTime;
import java.util.Optional;

@Mapper
public interface RefreshTokenMapper {
    void insert(RefreshToken refreshToken);

    Optional<RefreshToken> findByTokenHash(@Param("tokenHash") String tokenHash);

    // 변경된 행 수 반환 (0이면 만료됐거나 이미 교체된 토큰)
    int updateToken(@Param("oldTokenHash") String oldTokenHash,
                    @Param("newTokenHash") String newTokenHash,
                    @Param("expiresAt") OffsetDateTime expiresAt);

    int deleteByTokenHash(@Param("tokenHash") String tokenHash);

}
