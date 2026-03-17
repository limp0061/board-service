package com.example.board_service.post.dto;

import com.example.board_service.post.domain.Post;
import java.time.LocalDateTime;

public record PostListResponse(
        Long id,
        String authorName,
        String title,
        LocalDateTime createdAt
) {
    public static PostListResponse from(Post post) {
        return new PostListResponse(
                post.getId(),
                post.getMember() != null ? post.getMember().getName() : null,
                post.getTitle(),
                post.getCreatedAt()
        );
    }
}
