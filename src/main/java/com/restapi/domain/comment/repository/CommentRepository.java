package com.restapi.domain.comment.repository;

import com.restapi.domain.comment.entity.Comment;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CommentRepository extends JpaRepository<Comment, Long> {
    Page<Comment> findAllCommentsByPostId(Long postId, Pageable pageable);
}
