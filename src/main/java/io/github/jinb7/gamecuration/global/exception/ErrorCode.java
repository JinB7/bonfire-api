package io.github.jinb7.gamecuration.global.exception;

import lombok.Getter;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;

@Getter
@RequiredArgsConstructor
public enum ErrorCode {

    // 공통
    // @Valid 검증 실패, 요청 JSON 형식 오류, 경로 변수 타입 불일치(/games/abc 등)
    INVALID_INPUT(HttpStatus.BAD_REQUEST, "잘못된 입력입니다."),
    // 따로 처리하지 않은 모든 예외 (DB 오류, Steam API 장애 등)
    INTERNAL_SERVER_ERROR(HttpStatus.INTERNAL_SERVER_ERROR, "서버 내부 오류가 발생했습니다."),

    // 게임
    // games 테이블에 없는 appId로 게임 상세 조회
    GAME_NOT_FOUND(HttpStatus.NOT_FOUND, "존재하지 않는 게임입니다."),

    // 큐레이션
    // 존재하지 않는 id로 큐레이션 리스트 상세 조회
    CURATION_LIST_NOT_FOUND(HttpStatus.NOT_FOUND, "존재하지 않는 큐레이션 리스트입니다."),
    // 작성자가 아닌 회원이 큐레이션 리스트 수정·삭제 (비회원이 만든 리스트 포함)
    CURATION_LIST_FORBIDDEN(HttpStatus.FORBIDDEN, "큐레이션 리스트에 대한 권한이 없습니다."),

    // 회원
    // 토큰은 유효하지만 회원이 존재하지 않음 (탈퇴 등)
    MEMBER_NOT_FOUND(HttpStatus.NOT_FOUND, "존재하지 않는 회원입니다."),

    // 인증
    // 로그인이 필요한 API에 토큰이 없거나 유효하지 않음
    UNAUTHORIZED(HttpStatus.UNAUTHORIZED, "로그인이 필요합니다."),
    // 없거나 만료됐거나 이미 교체된 refresh token으로 재발급 요청
    INVALID_REFRESH_TOKEN(HttpStatus.UNAUTHORIZED, "유효하지 않은 리프레시 토큰입니다.");

    private final HttpStatus status;
    private final String message;
}
