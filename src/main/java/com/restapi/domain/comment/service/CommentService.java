package com.restapi.domain.comment.service;

import com.restapi.domain.comment.dto.CommentCreateRequest;
import com.restapi.domain.comment.dto.CommentResponse;
import com.restapi.domain.comment.dto.CommentUpdateRequest;
import com.restapi.domain.comment.entity.Comment;
import com.restapi.domain.comment.repository.CommentRepository;
import com.restapi.domain.post.entity.Post;
import com.restapi.domain.post.repository.PostRepository;
import com.restapi.global.exception.CustomException;
import com.restapi.global.exception.ErrorCode;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
@Transactional(readOnly = true)
public class CommentService {

    private final CommentRepository commentRepository;
    private final PostRepository postRepository;

    @Transactional
    public Long createComment(Long postId, CommentCreateRequest request) {
        Post post = postRepository.findById(postId).orElseThrow(
                () -> new CustomException(ErrorCode.POST_NOT_FOUND));

        Comment comment = Comment.createComment(request.content(),request.author(),post);
        commentRepository.save(comment);
        return comment.getId();
    }

    @Transactional
    public void updateComment(Long commentId, CommentUpdateRequest request) {
        Comment comment = commentRepository.findById(commentId).orElseThrow(
                () -> new CustomException(ErrorCode.COMMENT_NOT_FOUND)
        );

        comment.updateComment(request.content(),request.author());
    }

    @Transactional
    public void deleteComment(Long commentId) {
        Comment comment = commentRepository.findById(commentId).orElseThrow(
                () -> new CustomException(ErrorCode.COMMENT_NOT_FOUND)
        );
        commentRepository.delete(comment);
    }

    public Page<CommentResponse> findAllComments(Long postId, Pageable pageable) {
        Page<Comment> comments = commentRepository.findAllCommentsByPostId(postId, pageable);
        return comments.map(CommentResponse::from);
    }
}
