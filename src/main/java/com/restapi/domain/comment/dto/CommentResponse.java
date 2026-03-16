package com.restapi.domain.comment.dto;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.restapi.domain.comment.entity.Comment;

import java.time.LocalDateTime;

public record CommentResponse(
        String content,
        String author,
        @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
        LocalDateTime createdAt,
        @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
        LocalDateTime updatedAt
) {
    public static CommentResponse from(Comment comment) {
        return new CommentResponse(comment.getContent(),  comment.getAuthor(), comment.getCreatedAt(), comment.getUpdatedAt());
    }
}
