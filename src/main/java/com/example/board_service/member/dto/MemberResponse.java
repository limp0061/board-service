package com.example.board_service.member.dto;

import com.example.board_service.member.domain.Member;

public record MemberResponse(
        Long id,
        String name,
        String email,
        String phone
) {

    public static MemberResponse from(Member member) {
        return new MemberResponse(
                member.getId(),
                member.getName(),
                member.getEmail(),
                member.getPhone()
        );
    }
}
