package com.example.board_service.post.dto;

import com.example.board_service.post.domain.Post;
import java.time.LocalDateTime;

public record PostSaveResponse(
        Long id,
        String authorName,
        String title,
        LocalDateTime createdAt,
        LocalDateTime updatedAt
) {
    public static PostSaveResponse from(Post post) {
        return new PostSaveResponse(
                post.getId(),
                post.getMember() != null ? post.getMember().getName() : null,
                post.getTitle(),
                post.getCreatedAt(),
                post.getUpdatedAt()
        );
    }
}
