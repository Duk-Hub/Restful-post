package com.restapi.domain.comment.dto;

import jakarta.validation.constraints.NotBlank;

public record CommentCreateRequest(
        @NotBlank(message = "내용을 입력하세요.")
        String content,
        @NotBlank(message = "작성자를 입력하세요.")
        String author
) {
}
