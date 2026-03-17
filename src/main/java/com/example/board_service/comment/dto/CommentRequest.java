package com.example.board_service.comment.dto;

import jakarta.validation.constraints.NotBlank;

public record CommentRequest(
        Long parentId,

        @NotBlank(message = "내용을 입력해주세요")
        String content
) {
}
