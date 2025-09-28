package com.adnan.BlogApp.Entities;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;
import org.hibernate.annotations.CreationTimestamp;
import org.springframework.data.annotation.CreatedDate;

import java.time.LocalDate;

@Entity
@Getter
@Setter
@Table(name = "COMMENTS_TBL")
public class CommentsEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer commentId;
    private String name;
    private String email;
    @Lob
    private String content;
    @CreationTimestamp
    private LocalDate createdOn;
    @ManyToOne
    @JoinColumn(name="post_id")
    public PostsEntity post;
}
