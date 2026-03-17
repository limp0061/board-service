package com.example.board_service.post.repository;

import com.example.board_service.member.domain.Member;
import com.example.board_service.post.domain.Post;
import com.example.board_service.post.domain.PostLike;
import org.springframework.data.jpa.repository.JpaRepository;

public interface PostLikeRepository extends JpaRepository<PostLike, Long> {

    boolean existsByPostAndMember(Post post, Member member);

    void deleteByPostAndMember(Post post, Member member);
}
