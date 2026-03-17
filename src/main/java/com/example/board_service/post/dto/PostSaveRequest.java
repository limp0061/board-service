package com.example.board_service.post.dto;

import com.example.board_service.member.domain.Member;
import com.example.board_service.post.domain.Post;
import jakarta.validation.constraints.NotBlank;

public record PostSaveRequest(

        @NotBlank(message = "게시글 제목을 입력해주세요")
        String title,

        @NotBlank(message = "게시글 내용을 입력해주세요")
        String content
) {
    public Post toEntity(Member member) {
        return Post.builder()
                .member(member)
                .title(title)
                .content(content)
                .build();
    }
}
