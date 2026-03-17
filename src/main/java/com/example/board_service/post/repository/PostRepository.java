package com.example.board_service.post.repository;

import com.example.board_service.post.domain.Post;
import java.util.Optional;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

public interface PostRepository extends JpaRepository<Post, Long>, PostRepositoryCustom {
    Optional<Post> findByIdAndDeletedAtIsNull(Long id);

    @Modifying
    @Query("UPDATE Post p SET p.viewCount = p.viewCount + 1 where p.id = :id")
    void incrementViewCount(@Param(value = "id") Long postId);

    @Modifying(clearAutomatically = true, flushAutomatically = true)
    @Query("UPDATE Post p SET p.likeCount = p.likeCount + 1 where p.id = :id")
    void incrementLikeCount(@Param(value = "id") Long postId);

    @Modifying(clearAutomatically = true)
    @Query("UPDATE Post p SET p.likeCount = p.likeCount - 1 where p.id = :id")
    void decrementLikeCount(@Param(value = "id") Long postId);
}
