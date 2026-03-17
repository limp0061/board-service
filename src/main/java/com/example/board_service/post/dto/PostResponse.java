package com.example.board_service.post.dto;

import com.example.board_service.post.domain.Post;
import java.time.LocalDateTime;

public record PostResponse(
        Long id,
        String authorName,
        String title,
        String content,
        int viewCount,
        int likeCount,
        LocalDateTime updatedAt
) {
    public static PostResponse from(Post post) {
        return new PostResponse(
                post.getId(),
                post.getMember() != null ? post.getMember().getName() : null,
                post.getTitle(),
                post.getContent(),
                post.getViewCount(),
                post.getLikeCount(),
                post.getUpdatedAt()
        );
    }
}
