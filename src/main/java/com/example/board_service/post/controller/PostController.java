package com.example.board_service.post.controller;

import com.example.board_service.common.exception.ApiResponse;
import com.example.board_service.post.dto.PostLikeResponse;
import com.example.board_service.post.dto.PostListResponse;
import com.example.board_service.post.dto.PostResponse;
import com.example.board_service.post.dto.PostSaveRequest;
import com.example.board_service.post.dto.PostSaveResponse;
import com.example.board_service.post.dto.PostSearchRequest;
import com.example.board_service.post.dto.PostUpdateRequest;
import com.example.board_service.post.service.PostService;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.data.web.PageableDefault;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/posts")
@RequiredArgsConstructor
public class PostController {

    private final PostService postService;

    @PostMapping
    public ResponseEntity<ApiResponse<PostSaveResponse>> registerPost(
            @Valid @RequestBody PostSaveRequest postSaveRequest,
            HttpServletRequest request
    ) {
        Long memberId = (Long) request.getAttribute("memberId");
        PostSaveResponse postSaveResponse = postService.registerPost(postSaveRequest, memberId);

        return ResponseEntity.status(HttpStatus.CREATED).body(
                ApiResponse.success(postSaveResponse)
        );
    }

    @PatchMapping("/{id}")
    public ResponseEntity<ApiResponse<PostSaveResponse>> updatePost(
            @PathVariable Long id,
            @RequestBody PostUpdateRequest postUpdateRequest,
            HttpServletRequest request
    ) {
        Long memberId = (Long) request.getAttribute("memberId");
        PostSaveResponse postSaveResponse = postService.updatePost(postUpdateRequest, id, memberId);

        return ResponseEntity.status(HttpStatus.OK).body(
                ApiResponse.success(postSaveResponse)
        );
    }

    @GetMapping("/{id}")
    public ResponseEntity<ApiResponse<PostResponse>> getPost(
            @PathVariable Long id
    ) {
        PostResponse post = postService.getPost(id);
        return ResponseEntity.status(HttpStatus.OK).body(ApiResponse.success(post));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<ApiResponse<Void>> deletePost(
            @PathVariable Long id,
            HttpServletRequest request
    ) {
        Long memberId = (Long) request.getAttribute("memberId");
        postService.deletePost(id, memberId);
        return ResponseEntity.status(HttpStatus.NO_CONTENT).build();
    }

    @GetMapping
    public ResponseEntity<ApiResponse<Page<PostListResponse>>> getPosts(
            @PageableDefault(size = 10, sort = "createdAt", direction = Sort.Direction.DESC) Pageable pageable,
            @ModelAttribute PostSearchRequest postSearchRequest
    ) {
        Page<PostListResponse> postList = postService.getPostList(pageable, postSearchRequest);
        return ResponseEntity.ok(ApiResponse.success(postList));
    }

    @PostMapping("/{id}/like")
    public ResponseEntity<ApiResponse<PostLikeResponse>> likePost(
            @PathVariable Long id,
            HttpServletRequest request
    ) {
        Long memberId = (Long) request.getAttribute("memberId");
        PostLikeResponse postLikeResponse = postService.toggleLike(id, memberId);

        return ResponseEntity.ok(
                ApiResponse.success(postLikeResponse)
        );
    }
}
