package io.github.jinb7.gamecuration.global.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.oauth2.jose.jws.MacAlgorithm;
import org.springframework.security.oauth2.jwt.JwtDecoder;
import org.springframework.security.oauth2.jwt.JwtEncoder;
import org.springframework.security.oauth2.jwt.NimbusJwtDecoder;
import org.springframework.security.oauth2.jwt.NimbusJwtEncoder;

import javax.crypto.SecretKey;
import javax.crypto.spec.SecretKeySpec;
import java.util.Base64;

// JWT 발급·검증 Bean 설정 (HS256: 발급과 검증이 같은 SecretKey로 서명을 계산해 위조 여부를 판단)
@Configuration
public class JwtConfig {

    private final SecretKey secretKey;

    public JwtConfig(JwtProperties jwtProperties) {
        byte[] keyBytes = Base64.getDecoder().decode(jwtProperties.secret());

        this.secretKey = new SecretKeySpec(keyBytes, "HmacSHA256");
    }

    // 토큰 발급용: claims를 넣고 encode()하면 서명된 JWT 문자열 반환
    @Bean
    public JwtEncoder jwtEncoder() {
        return NimbusJwtEncoder.withSecretKey(secretKey)
                .algorithm(MacAlgorithm.HS256)
                .build();
    }

    // 토큰 검증용: resource-server가 요청마다 서명·만료(exp)를 검증, 실패 시 401
    @Bean
    public JwtDecoder jwtDecoder() {
        return NimbusJwtDecoder.withSecretKey(secretKey)
                .macAlgorithm(MacAlgorithm.HS256)
                .build();
    }
}
