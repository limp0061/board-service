package com.example.board_service.comment.dto;

import com.example.board_service.comment.domain.Comment;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

public record CommentResponse(
        Long id,
        Long parentId,
        String authorName,
        String content,
        LocalDateTime createdAt,
        List<CommentResponse> children
) {
    public static CommentResponse of(Comment comment) {
        return new CommentResponse(
                comment.getId(),
                comment.getParent() != null ? comment.getParent().getId() : null,
                comment.getMember() != null ? comment.getMember().getName() : null,
                comment.getDeletedAt() != null ? null : comment.getContent(),
                comment.getCreatedAt(),
                new ArrayList<>()
        );
    }
}
