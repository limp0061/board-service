package com.example.board_service.post.repository;

import com.example.board_service.post.domain.Post;
import com.example.board_service.post.dto.PostSearchRequest;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

public interface PostRepositoryCustom {
    Page<Post> findAllByDeletedAtIsNull(Pageable pageable, PostSearchRequest request);
}
