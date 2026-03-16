package com.restapi.domain.post.service;

import com.restapi.domain.post.dto.PostCreateRequest;
import com.restapi.domain.post.dto.PostResponse;
import com.restapi.domain.post.dto.PostSummaryResponse;
import com.restapi.domain.post.dto.PostUpdateRequest;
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
public class PostService {

    private final PostRepository postRepository;

    @Transactional
    public Long createPost(PostCreateRequest request) {
        Post post = Post.createPost(
                request.title(),
                request.author(),
                request.content());

        postRepository.save(post);
        return post.getId();
    }

    @Transactional
    public void updatePost(Long postId, PostUpdateRequest request) {
        Post post = postRepository.findById(postId).orElseThrow(
                () -> new CustomException(ErrorCode.POST_NOT_FOUND));

        post.updatePost(request.title(), request.author(), request.content());
    }

    @Transactional
    public void delete(Long postId) {
        Post post = postRepository.findById(postId).orElseThrow(
                () -> new CustomException(ErrorCode.POST_NOT_FOUND));
        postRepository.delete(post);
    }

    public Page<PostSummaryResponse> findAll(Pageable pageable) {
        Page<Post> posts = postRepository.findAll(pageable);

        return posts.map(PostSummaryResponse::of);
    }

    public PostResponse findById(Long postId) {
        Post post = postRepository.findById(postId).orElseThrow(
                () -> new CustomException(ErrorCode.POST_NOT_FOUND)
        );

        return PostResponse.of(post);
    }
}
