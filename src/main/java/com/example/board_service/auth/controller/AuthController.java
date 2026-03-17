package com.example.board_service.auth.controller;

import com.example.board_service.auth.dto.LoginRequest;
import com.example.board_service.auth.dto.LoginResponse;
import com.example.board_service.auth.dto.SignUpRequest;
import com.example.board_service.auth.service.AuthService;
import com.example.board_service.common.exception.ApiResponse;
import com.example.board_service.member.dto.MemberResponse;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/auth")
@RequiredArgsConstructor
public class AuthController {

    private final AuthService memberService;

    @PostMapping("/signup")
    public ResponseEntity<ApiResponse<MemberResponse>> signUp(
            @Valid @RequestBody SignUpRequest request
    ) {
        MemberResponse memberResponse = memberService.registerMember(request);
        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(ApiResponse.success(memberResponse));
    }

    @PostMapping("/login")
    public ResponseEntity<ApiResponse<LoginResponse>> login(
            @Valid @RequestBody LoginRequest request
    ) {
        LoginResponse loginResponse = memberService.loginMember(request);
        return ResponseEntity
                .ok(ApiResponse.success(loginResponse));
    }

}
