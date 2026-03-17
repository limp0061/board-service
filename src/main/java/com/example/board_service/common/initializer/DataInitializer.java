package com.example.board_service.common.initializer;

import com.example.board_service.comment.domain.Comment;
import com.example.board_service.comment.repository.CommentRepository;
import com.example.board_service.member.domain.Member;
import com.example.board_service.member.repository.MemberRepository;
import com.example.board_service.post.domain.Post;
import com.example.board_service.post.repository.PostRepository;
import java.util.List;
import lombok.RequiredArgsConstructor;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;

@Component
@RequiredArgsConstructor
@Transactional
public class DataInitializer implements CommandLineRunner {

    private final MemberRepository memberRepository;
    private final PostRepository postRepository;
    private final CommentRepository commentRepository;

    @Override
    public void run(String... args) throws Exception {
        Member member1 = Member.builder()
                .name("홍길동").email("hong@test.com")
                .password("123456")
                .build();

        Member member2 = Member.builder()
                .name("김철수").email("kim@test.com")
                .password("123456")
                .build();

        memberRepository.saveAll(List.of(member1, member2));

        Post post1 = Post.builder()
                .member(member1).title("첫번째 글").content("내용입니다").build();
        postRepository.save(post1);

        Comment root = Comment.of(member1, post1, "루트 댓글", null);
        commentRepository.save(root);

        Comment child = Comment.of(member2, post1, "대댓글입니다", root);
        commentRepository.save(child);
    }
}
