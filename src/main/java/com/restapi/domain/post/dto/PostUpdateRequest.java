package com.restapi.domain.post.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public record PostUpdateRequest(
        @NotBlank(message = "제목을 입력하세요.")
        @Size(max = 50, message = "제목은 최대 50글자입니다.")
        String title,

        @NotBlank(message = "작성자를 입력하세요.")
        @Size(max = 20, message = "작성자는 최대 20글자입니다.")
        String author,

        @NotBlank(message = "내용을 입력하세요.")
        String content
) {
}
