package com.example.board_service.auth.dto;

import com.example.board_service.common.annotation.ValidEmail;
import com.example.board_service.common.annotation.ValidPassword;
import com.example.board_service.member.domain.Member;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;

public record SignUpRequest(

        @ValidEmail
        String email,

        @ValidPassword
        String password,

        @NotBlank(message = "이름을 입력해주세요")
        String name,

        @Pattern(regexp = "\\d{2,3}-\\d{3,4}-\\d{4}", message = "전환번호 형식이 올바르지 않습니다")
        String phone
) {

    public Member toEntity() {
        return Member.builder()
                .email(email)
                .password(password)
                .name(name)
                .phone(phone)
                .build();
    }

}
