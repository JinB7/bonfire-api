package io.github.jinb7.gamecuration.domain.auth.oauth2;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.security.core.AuthenticationException;
import org.springframework.security.web.authentication.SimpleUrlAuthenticationFailureHandler;
import org.springframework.stereotype.Component;
import org.springframework.web.util.UriComponentsBuilder;

import java.io.IOException;

// 카카오 로그인 취소·실패 시 프론트로 redirect
@Slf4j
@Component
public class OAuth2FailureHandler extends SimpleUrlAuthenticationFailureHandler {

    private final String failureUrl;

    public OAuth2FailureHandler(@Value("${app.frontend-url}") String frontendUrl) {
        // 예: http://localhost:3000?error=login_failed
        this.failureUrl = UriComponentsBuilder.fromUriString(frontendUrl)
                .path("/login")
                .queryParam("error", "login_failed")
                .toUriString();
    }

    @Override
    public void onAuthenticationFailure(HttpServletRequest request, HttpServletResponse response,
                                        AuthenticationException exception) throws IOException {
        // 원인은 로그에만 남기고 프론트에는 실패 여부만 전달
        log.warn("카카오 로그인 실패: {}", exception.getMessage());
        getRedirectStrategy().sendRedirect(request, response, failureUrl);
    }
}
