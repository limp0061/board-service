package com.example.board_service.post.repository;

import static com.example.board_service.common.utils.QueryUtils.getOrderSpecifier;
import static com.example.board_service.post.domain.QPost.post;

import com.example.board_service.post.domain.Post;
import com.example.board_service.post.dto.PostSearchRequest;
import com.querydsl.core.types.dsl.BooleanExpression;
import com.querydsl.jpa.impl.JPAQuery;
import com.querydsl.jpa.impl.JPAQueryFactory;
import java.util.List;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.support.PageableExecutionUtils;
import org.springframework.stereotype.Repository;

@Repository
@RequiredArgsConstructor
public class PostRepositoryImpl implements PostRepositoryCustom {

    private final JPAQueryFactory queryFactory;

    @Override
    public Page<Post> findAllByDeletedAtIsNull(Pageable pageable, PostSearchRequest request) {
        List<Post> content = queryFactory.selectFrom(post)
                .where(
                        containsTitleOrContent(request.keyword()),
                        isNotDeleted()
                )
                .offset(pageable.getOffset())
                .limit(pageable.getPageSize())
                .orderBy(getOrderSpecifier(pageable.getSort(), post))
                .fetch();

        JPAQuery<Long> countQuery = queryFactory.select(post.count())
                .from(post)
                .where(
                        containsTitleOrContent(request.keyword())
                );

        return PageableExecutionUtils.getPage(content, pageable, countQuery::fetchOne);
    }

    private BooleanExpression containsTitleOrContent(String keyword) {

        if (keyword == null || keyword.isEmpty()) {
            return null;
        }
        return post.title.contains(keyword).or(post.content.contains(keyword));
    }

    private BooleanExpression isNotDeleted() {
        return post.deletedAt.isNull();
    }
}
