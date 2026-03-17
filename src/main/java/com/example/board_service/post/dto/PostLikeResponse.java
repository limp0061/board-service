package com.example.board_service.post.dto;

public record PostLikeResponse(
        boolean liked,
        int likeCount
) {
}
