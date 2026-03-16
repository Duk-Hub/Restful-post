package com.restapi.domain.post.dto;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.restapi.domain.post.entity.Post;

import java.time.LocalDateTime;

public record PostResponse(
        Long postId,
        String title,
        String author,
        String content,
        @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
        LocalDateTime createdAt,
        @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
        LocalDateTime updatedAt
) {
    public static PostResponse of(Post post) {
        return new PostResponse(post.getId(), post.getTitle(), post.getAuthor(), post.getContent(), post.getCreatedAt(), post.getUpdatedAt());
    }
}
