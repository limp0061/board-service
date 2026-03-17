package com.example.board_service.auth.service;

import com.example.board_service.auth.dto.LoginRequest;
import com.example.board_service.auth.dto.LoginResponse;
import com.example.board_service.auth.dto.SignUpRequest;
import com.example.board_service.common.exception.BusinessException;
import com.example.board_service.common.exception.ErrorCode;
import com.example.board_service.common.jwt.JwtUtil;
import com.example.board_service.member.domain.Member;
import com.example.board_service.member.dto.MemberResponse;
import com.example.board_service.member.repository.MemberRepository;
import com.example.board_service.member.service.MemberValidator;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
@Transactional(readOnly = true)
public class AuthService {

    private final MemberValidator memberValidator;
    private final MemberRepository memberRepository;
    private final JwtUtil jwtUtil;

    @Transactional
    public MemberResponse registerMember(SignUpRequest request) {
        memberValidator.validateDuplicateEmail(request.email());

        Member member = request.toEntity();
        memberRepository.save(member);

        return MemberResponse.from(member);
    }

    public LoginResponse loginMember(LoginRequest request) {

        Member member = memberRepository.findByEmail(request.email())
                .orElseThrow(() -> new BusinessException(ErrorCode.LOGIN_FAILED));

        if (!member.getEmail().equals(request.email())) {
            throw new BusinessException(ErrorCode.LOGIN_FAILED);
        }

        String accessToken = jwtUtil.createToken(member.getId());
        return new LoginResponse(accessToken);
    }
}
