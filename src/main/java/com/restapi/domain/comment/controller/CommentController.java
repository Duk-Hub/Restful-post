package com.restapi.domain.comment.controller;

import com.restapi.domain.comment.dto.CommentCreateRequest;
import com.restapi.domain.comment.dto.CommentResponse;
import com.restapi.domain.comment.dto.CommentUpdateRequest;
import com.restapi.domain.comment.service.CommentService;
import com.restapi.global.response.ApiResponse;
import io.swagger.v3.oas.annotations.Operation;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springdoc.core.annotations.ParameterObject;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.web.PageableDefault;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.net.URI;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api")
public class CommentController {

    private final CommentService commentService;

    @PostMapping("/posts/{postId}/comments")
    @Operation(summary = "댓글 생성")
    public ResponseEntity<Void> addComment(@PathVariable Long postId,
                                        @RequestBody @Valid CommentCreateRequest request) {
        Long commentId = commentService.createComment(postId, request);
        URI uri = URI.create("/api/comments/" + commentId);
        return ResponseEntity.created(uri).build();
    }

    @GetMapping("/posts/{postId}/comments")
    @Operation(summary = "게시글 댓글 조회")
    public ResponseEntity<ApiResponse<Page<CommentResponse>>> findAllComments(
            @PathVariable Long postId,
            @ParameterObject Pageable pageable) {
        return ResponseEntity.ok()
                .body(ApiResponse.success(commentService.findAllComments(postId, pageable)));
    }

    @PatchMapping("/comments/{commentId}")
    @Operation(summary = "댓글 수정")
    public ResponseEntity<Void> updateComment(@PathVariable Long commentId,
                                           @RequestBody @Valid CommentUpdateRequest request) {
        commentService.updateComment(commentId, request);
        return ResponseEntity.noContent().build();
    }

    @DeleteMapping("/comments/{commentId}")
    @Operation(summary = "댓글 삭제")
    public ResponseEntity<Void> deleteComment(@PathVariable Long commentId) {
        commentService.deleteComment(commentId);
        return ResponseEntity.noContent().build();
    }

}
