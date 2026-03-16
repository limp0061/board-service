package com.example.board_service.auth.dto;

import com.example.board_service.common.annotation.ValidEmail;
import com.example.board_service.common.annotation.ValidPassword;

public record LoginRequest(

        @ValidEmail
        String email,

        @ValidPassword
        String password
) {
}
