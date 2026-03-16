package com.restapi.domain.post.entity;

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
public class Post extends BaseEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, length = 50)
    private String title;

    @Column(nullable = false, length = 20)
    private String author;

    @Column(nullable = false)
    private String content;

    private Post(String title, String author, String content) {
        this.title = title;
        this.author = author;
        this.content = content;
    }

    public static Post createPost(String title, String author, String content) {
        return new Post(title, author, content);
    }

    public void updatePost(String title, String author, String content) {
        this.title = title == null ? this.title : title;
        this.author = author == null ? this.author : author;
        this.content = content == null ? this.content : content;
    }
}
