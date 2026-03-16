package com.restapi.domain.post.dto;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.restapi.domain.post.entity.Post;

import java.time.LocalDateTime;

public record PostSummaryResponse(
        Long postId,
        String title,
        @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
        LocalDateTime createdAt
) {
    public static PostSummaryResponse of(Post post) {
        return new PostSummaryResponse(post.getId(), post.getTitle(), post.getCreatedAt());
    }
}
