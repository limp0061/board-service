package com.example.board_service.post.service;

import com.example.board_service.common.exception.BusinessException;
import com.example.board_service.common.exception.ErrorCode;
import com.example.board_service.member.domain.Member;
import com.example.board_service.member.repository.MemberRepository;
import com.example.board_service.post.domain.Post;
import com.example.board_service.post.domain.PostLike;
import com.example.board_service.post.dto.PostLikeResponse;
import com.example.board_service.post.dto.PostListResponse;
import com.example.board_service.post.dto.PostResponse;
import com.example.board_service.post.dto.PostSaveRequest;
import com.example.board_service.post.dto.PostSaveResponse;
import com.example.board_service.post.dto.PostSearchRequest;
import com.example.board_service.post.dto.PostUpdateRequest;
import com.example.board_service.post.repository.PostLikeRepository;
import com.example.board_service.post.repository.PostRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
@Transactional(readOnly = true)
public class PostService {

    private final PostRepository postRepository;
    private final PostLikeRepository postLikeRepository;
    private final MemberRepository memberRepository;

    @Transactional
    public PostSaveResponse registerPost(PostSaveRequest request, Long memberId) {
        Member member = memberRepository.findById(memberId)
                .orElseThrow(() -> new BusinessException(ErrorCode.MEMBER_NOT_FOUND));

        Post post = request.toEntity(member);
        postRepository.save(post);

        return PostSaveResponse.from(post);
    }

    @Transactional
    public PostSaveResponse updatePost(PostUpdateRequest request, Long postId, Long memberId) {
        if (request.title() == null && request.content() == null) {
            throw new BusinessException(ErrorCode.INVALID_VALUE);
        }

        Post post = postRepository.findByIdAndDeletedAtIsNull(postId)
                .orElseThrow(() -> new BusinessException(ErrorCode.POST_NOT_FOUND));

        if (!post.getMember().getId().equals(memberId)) {
            throw new BusinessException(ErrorCode.NOT_MATCH_AUTHOR);
        }

        post.updatePost(request.title(), request.content());
        return PostSaveResponse.from(post);
    }

    @Transactional
    public PostResponse getPost(Long postId) {

        postRepository.incrementViewCount(postId);
        Post post = postRepository.findByIdAndDeletedAtIsNull(postId)
                .orElseThrow(() -> new BusinessException(ErrorCode.POST_NOT_FOUND));

        return PostResponse.from(post);
    }

    @Transactional
    public void deletePost(Long postId, Long memberId) {
        Post post = postRepository.findByIdAndDeletedAtIsNull(postId)
                .orElseThrow(() -> new BusinessException(ErrorCode.POST_NOT_FOUND));

        if (!post.getMember().getId().equals(memberId)) {
            throw new BusinessException(ErrorCode.NOT_MATCH_AUTHOR);
        }

        post.softDelete();
    }

    public Page<PostListResponse> getPostList(Pageable pageable, PostSearchRequest request) {
        return postRepository.findAllByDeletedAtIsNull(pageable, request)
                .map(PostListResponse::from);
    }

    @Transactional
    public PostLikeResponse toggleLike(Long postId, Long memberId) {

        Post post = postRepository.findByIdAndDeletedAtIsNull(postId)
                .orElseThrow(() -> new BusinessException(ErrorCode.POST_NOT_FOUND));

        Member member = memberRepository.findById(memberId)
                .orElseThrow(() -> new BusinessException(ErrorCode.MEMBER_NOT_FOUND));

        boolean liked = false;
        if (postLikeRepository.existsByPostAndMember(post, member)) {
            postLikeRepository.deleteByPostAndMember(post, member);
            postRepository.decrementLikeCount(postId);
        } else {
            postLikeRepository.save(PostLike.of(post, member));
            postRepository.incrementLikeCount(postId);
            liked = true;
        }

        Post updatedPost = postRepository.findByIdAndDeletedAtIsNull(postId)
                .orElseThrow(() -> new BusinessException(ErrorCode.POST_NOT_FOUND));

        return new PostLikeResponse(liked, updatedPost.getLikeCount());
    }
}
