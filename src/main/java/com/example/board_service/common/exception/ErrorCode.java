package com.example.board_service.common.exception;

import lombok.Getter;
import org.springframework.http.HttpStatus;

@Getter
public enum ErrorCode {

    INVALID_VALUE(org.springframework.http.HttpStatus.BAD_REQUEST, "입력한 값이 올바르지 않습니다"),
    DUPLICATE_EMAIL(org.springframework.http.HttpStatus.CONFLICT, "이미 존재하는 이메일 주소입니다"),
    LOGIN_FAILED(org.springframework.http.HttpStatus.BAD_REQUEST, "아이디 또는 비밀번호가 일치하지 않습니다"),
    TOKEN_EXPIRED(org.springframework.http.HttpStatus.BAD_REQUEST, "토큰이 만료되었습니다"),
    INVALID_TOKEN(org.springframework.http.HttpStatus.BAD_REQUEST, "유효하지 않은 토큰입니다");

    private final HttpStatus httpStatus;
    private final String message;

    ErrorCode(HttpStatus httpStatus, String message) {
        this.httpStatus = httpStatus;
        this.message = message;
    }

}
