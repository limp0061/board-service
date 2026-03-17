package com.example.board_service.common.filter;

import com.example.board_service.common.exception.BusinessException;
import com.example.board_service.common.exception.ErrorCode;
import com.example.board_service.common.jwt.JwtUtil;
import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;

@RequiredArgsConstructor
@Component
public class JwtFilter extends OncePerRequestFilter {

    private final JwtUtil jwtUtil;

    @Override
    protected void doFilterInternal(HttpServletRequest request, HttpServletResponse response, FilterChain filterChain)
            throws ServletException, IOException {

        String path = request.getRequestURI();
        if (path.startsWith("/api/auth")) {
            filterChain.doFilter(request, response);
            return;
        }

        String header = request.getHeader("Authorization");
        if (header == null || !header.startsWith("Bearer ")) {
            sendError(response, "토큰이 없습니다", ErrorCode.TOKEN_NOT_FOUND.name());
            return;
        }

        try {
            String token = header.replace("Bearer ", "");
            Long memberId = jwtUtil.getMemberId(token);
            request.setAttribute("memberId", memberId);

            filterChain.doFilter(request, response);
        } catch (BusinessException e) {
            sendError(response, e.getMessage(), e.getErrorCode().name());
        }
    }

    private void sendError(HttpServletResponse response, String message, String code)
            throws IOException {
        response.setStatus(HttpServletResponse.SC_UNAUTHORIZED);
        response.setContentType("application/json;charset=UTF-8");
        response.getWriter().write(
                String.format(
                        "{\"success\":false,\"data\":null,\"message\":\"%s\",\"code\":\"%s\"}",
                        message, code
                )
        );
    }
}
