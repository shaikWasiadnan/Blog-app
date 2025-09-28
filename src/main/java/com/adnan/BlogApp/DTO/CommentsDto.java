package com.adnan.BlogApp.DTO;


import lombok.Data;
import org.hibernate.annotations.CreationTimestamp;

import java.time.LocalDate;
@Data
public class CommentsDto {

    private Integer commentId;
    private String name;
    private String email;
    private String content;

    private LocalDate createdOn;
    private Integer postId;
}
