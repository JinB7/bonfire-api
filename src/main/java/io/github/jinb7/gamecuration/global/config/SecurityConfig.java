package io.github.jinb7.gamecuration.global.config;

import io.github.jinb7.gamecuration.domain.auth.jwt.CookieBearerTokenResolver;
import io.github.jinb7.gamecuration.domain.auth.jwt.JwtAuthenticationEntryPoint;
import io.github.jinb7.gamecuration.domain.auth.oauth2.OAuth2FailureHandler;
import io.github.jinb7.gamecuration.domain.auth.oauth2.OAuth2SuccessHandler;
import io.github.jinb7.gamecuration.domain.auth.service.CustomOAuth2UserService;
import jakarta.servlet.DispatcherType;
import lombok.RequiredArgsConstructor;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.HttpMethod;
import org.springframework.security.config.Customizer;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.web.SecurityFilterChain;

@Configuration
@RequiredArgsConstructor
public class SecurityConfig {

    private final CustomOAuth2UserService customOAuth2UserService;
    private final OAuth2SuccessHandler oAuth2SuccessHandler;
    private final OAuth2FailureHandler oAuth2FailureHandler;
    private final CookieBearerTokenResolver cookieBearerTokenResolver;
    private final JwtAuthenticationEntryPoint jwtAuthenticationEntryPoint;

    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {
        http
                .csrf(csrf -> csrf.disable())
                .cors(Customizer.withDefaults())
                // 로그인 상태를 세션에 저장하지 않고 요청마다 토큰으로 확인
                .sessionManagement(session -> session.sessionCreationPolicy(SessionCreationPolicy.STATELESS))
                // 로그인·재발급과 조회(GET)는 누구나, 나머지는 로그인 필요
                .authorizeHttpRequests(auth -> auth
                        // 서버 오류가 401로 바뀌지 않도록 에러 응답 처리는 허용
                        .dispatcherTypeMatchers(DispatcherType.ERROR).permitAll()
                        // 컨테이너 헬스체크용 (다른 actuator 경로는 비공개)
                        .requestMatchers("/actuator/health").permitAll()
                        .requestMatchers("/api/auth/**").permitAll()
                        // 내 정보·내 큐레이션 조회는 GET이지만 로그인 필요 (아래 GET 허용보다 먼저 검사)
                        .requestMatchers("/api/v1/members/me").authenticated()
                        .requestMatchers("/api/v1/curation-lists/me/**").authenticated()
                        .requestMatchers(HttpMethod.GET, "/api/v1/**").permitAll()
                        // 큐레이션 생성은 비회원도 가능
                        .requestMatchers(HttpMethod.POST, "/api/v1/curation-lists").permitAll()
                        .anyRequest().authenticated())
                // 토큰 없이 로그인이 필요한 API를 호출하면 401
                .exceptionHandling(exception -> exception.authenticationEntryPoint(jwtAuthenticationEntryPoint))
                // 쿠키의 토큰을 JwtDecoder로 검증하고, 유효하지 않으면 401
                .oauth2ResourceServer(oauth2 -> oauth2
                        .bearerTokenResolver(cookieBearerTokenResolver)
                        .authenticationEntryPoint(jwtAuthenticationEntryPoint)
                        .jwt(Customizer.withDefaults()))
                .oauth2Login(oauth2 -> oauth2
                        .authorizationEndpoint(endpoint -> endpoint.baseUri("/api/auth/login"))
                        .userInfoEndpoint(userInfo -> userInfo.userService(customOAuth2UserService))
                        .successHandler(oAuth2SuccessHandler)
                        .failureHandler(oAuth2FailureHandler));

        return http.build();
    }
}
