package com.restapi.domain.comment.entity;

import com.restapi.domain.post.entity.Post;
import com.restapi.global.common.BaseEntity;
import jakarta.persistence.*;
import lombok.AccessLevel;
import lombok.Getter;
import lombok.NoArgsConstructor;
import org.hibernate.annotations.SoftDelete;

@Entity
@Getter
@NoArgsConstructor(access = AccessLevel.PROTECTED)
@SoftDelete(columnName = "is_deleted")
public class Comment extends BaseEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(nullable = false, name = "post_id")
    private Post post;

    @Column(nullable = false)
    private String content;

    @Column(nullable = false)
    private String author;


    private Comment(String content, String author, Post post) {
        this.post = post;
        this.content = content;
        this.author = author;
    }

    public static Comment createComment(String content, String author, Post post) {
        return new Comment(content, author, post);
    }


    public void updateComment(String content, String author){
        this.content = content;
        this.author = author;
    }
}
