package com.example.board_service.common.exception;

public record FieldErrorDetail(
        String field,
        String reason
) {
}
