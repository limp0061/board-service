package com.example.board_service.comment.service;

import com.example.board_service.comment.domain.Comment;
import com.example.board_service.comment.dto.CommentRequest;
import com.example.board_service.comment.dto.CommentResponse;
import com.example.board_service.comment.repository.CommentRepository;
import com.example.board_service.common.exception.BusinessException;
import com.example.board_service.common.exception.ErrorCode;
import com.example.board_service.member.domain.Member;
import com.example.board_service.member.repository.MemberRepository;
import com.example.board_service.post.domain.Post;
import com.example.board_service.post.repository.PostRepository;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
@Transactional(readOnly = true)
public class CommentService {

    private final CommentRepository commentRepository;
    private final MemberRepository memberRepository;
    private final PostRepository postRepository;

    @Transactional
    public CommentResponse registerComment(CommentRequest request, Long postId, Long memberId) {

        Member member = memberRepository.findById(memberId)
                .orElseThrow(() -> new BusinessException(ErrorCode.MEMBER_NOT_FOUND));

        Post post = postRepository.findById(postId)
                .orElseThrow(() -> new BusinessException(ErrorCode.POST_NOT_FOUND));

        Comment parentComment = null;
        if (request.parentId() != null) {
            parentComment = commentRepository.findById(request.parentId())
                    .orElse(null);
        }

        Comment comment = Comment.of(member, post, request.content(), parentComment);
        commentRepository.save(comment);

        return CommentResponse.of(comment);
    }

    @Transactional
    public void deleteComment(Long commentId, Long memberId) {
        Comment comment = commentRepository.findById(commentId)
                .orElseThrow(() -> new BusinessException(ErrorCode.COMMENT_NOT_FOUND));

        if (!comment.getMember().getId().equals(memberId)) {
            throw new BusinessException(ErrorCode.NOT_MATCH_AUTHOR);
        }

        comment.softDelete();
    }

    public List<CommentResponse> getComments(Long postId) {

        List<Comment> allComments = commentRepository.findAllByPostId(postId);

        Map<Long, CommentResponse> map = new LinkedHashMap<>();
        List<CommentResponse> roots = new ArrayList<>();
        for (Comment comment : allComments) {
            CommentResponse response = CommentResponse.of(comment);
            map.put(comment.getId(), response);

            if (comment.getParent() == null) {
                roots.add(response);
            } else {
                CommentResponse parentComment = map.get(comment.getParent().getId());
                if (parentComment != null) {
                    parentComment.children().add(response);
                }
            }
        }

        return roots;
    }
}
