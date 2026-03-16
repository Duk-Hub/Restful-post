package com.restapi.domain.post.controller;

import com.restapi.domain.post.dto.PostCreateRequest;
import com.restapi.domain.post.dto.PostResponse;
import com.restapi.domain.post.dto.PostSummaryResponse;
import com.restapi.domain.post.dto.PostUpdateRequest;
import com.restapi.domain.post.service.PostService;
import com.restapi.global.response.ApiResponse;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springdoc.core.annotations.ParameterObject;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.net.URI;

@Tag(name = "Post", description = "게시글 관련 API")
@RestController
@RequiredArgsConstructor
@RequestMapping("/api/posts")
public class PostController {

    private final PostService postService;

    @PostMapping
    @Operation(summary = "게시글 생성")
    public ResponseEntity<Void> createPost(@RequestBody @Valid PostCreateRequest request){
        Long postId = postService.createPost(request);
        URI uri = URI.create("/api/posts/" + postId);
        return ResponseEntity.created(uri).build();
    }

    @GetMapping
    @Operation(summary = "게시글 목록 조회")
    public ResponseEntity<ApiResponse<Page<PostSummaryResponse>>> posts(
            @ParameterObject Pageable pageable){
        Page<PostSummaryResponse> posts = postService.findAll(pageable);
        return ResponseEntity.ok()
                .body(ApiResponse.success(posts));
    }

    @GetMapping("/{postId}")
    @Operation(summary = "게시글 상세 조회")
    public ResponseEntity<ApiResponse<PostResponse>> getPost(@PathVariable Long postId){
        PostResponse post = postService.findById(postId);
        return  ResponseEntity.ok()
                .body(ApiResponse.success(post));
    }

    @PatchMapping("/{postId}")
    @Operation(summary = "게시글 수정")
    public ResponseEntity<Void> updatePost(@PathVariable Long postId, @RequestBody @Valid PostUpdateRequest request){
        postService.updatePost(postId, request);
        return ResponseEntity.noContent().build();
    }

    @DeleteMapping("/{postId}")
    @Operation(summary = "게시글 삭제")
    public ResponseEntity<Void> deletePost(@PathVariable Long postId){
        postService.delete(postId);
        return ResponseEntity.noContent().build();
    }
}
