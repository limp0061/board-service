package com.example.board_service.comment.controller;

import com.example.board_service.comment.dto.CommentRequest;
import com.example.board_service.comment.dto.CommentResponse;
import com.example.board_service.comment.service.CommentService;
import com.example.board_service.common.exception.ApiResponse;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.validation.Valid;
import java.util.List;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api")
@RequiredArgsConstructor
public class CommentController {

    private final CommentService commentService;

    @PostMapping("/posts/{id}/comments")
    public ResponseEntity<ApiResponse<CommentResponse>> registerComment(
            @PathVariable Long id,
            @Valid @RequestBody CommentRequest commentRequest,
            HttpServletRequest request
    ) {
        Long memberId = (Long) request.getAttribute("memberId");
        CommentResponse commentResponse = commentService.registerComment(commentRequest, id, memberId);

        return ResponseEntity.status(HttpStatus.CREATED).body(
                ApiResponse.success(commentResponse)
        );
    }

    @DeleteMapping("/posts/{id}/comments")
    public ResponseEntity<ApiResponse<Void>> deleteComment(
            @PathVariable Long id,
            HttpServletRequest request
    ) {
        Long memberId = (Long) request.getAttribute("memberId");
        commentService.deleteComment(id, memberId);

        return ResponseEntity.status(HttpStatus.NO_CONTENT).build();
    }

    @GetMapping("/comments/{id}")
    public ResponseEntity<ApiResponse<List<CommentResponse>>> getAllComments(
            @PathVariable Long id
    ) {
        List<CommentResponse> comments = commentService.getComments(id);
        return ResponseEntity.status(HttpStatus.OK).body(
                ApiResponse.success(comments)
        );
    }
}
