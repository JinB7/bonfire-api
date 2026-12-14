package io.github.jinb7.gamecuration.domain.auth.jwt;

import io.github.jinb7.gamecuration.global.common.ApiResponse;
import io.github.jinb7.gamecuration.global.exception.ErrorCode;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.http.MediaType;
import org.springframework.security.core.AuthenticationException;
import org.springframework.security.web.AuthenticationEntryPoint;
import org.springframework.stereotype.Component;
import tools.jackson.databind.json.JsonMapper;

import java.io.IOException;
import java.nio.charset.StandardCharsets;

// 인증 실패 시 401을 ApiResponse JSON으로 응답
@Component
@RequiredArgsConstructor
public class JwtAuthenticationEntryPoint implements AuthenticationEntryPoint {

    private final JsonMapper jsonMapper;

    // 토큰이 없거나 유효하지 않을 때 Spring Security가 호출
    @Override
    public void commence(HttpServletRequest request, HttpServletResponse response,
                         AuthenticationException authException) throws IOException {
        ErrorCode errorCode = ErrorCode.UNAUTHORIZED;

        response.setStatus(errorCode.getStatus().value());
        response.setContentType(MediaType.APPLICATION_JSON_VALUE);
        response.setCharacterEncoding(StandardCharsets.UTF_8.name());

        // 필터 단계라 객체가 자동으로 JSON이 되지 않아 직접 변환
        String body = jsonMapper.writeValueAsString(ApiResponse.fail(errorCode.getMessage()));
        response.getWriter().write(body);
    }
}
