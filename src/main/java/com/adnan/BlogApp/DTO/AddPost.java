package com.adnan.BlogApp.DTO;

import jakarta.persistence.Lob;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class AddPost {
    private Integer postId;
    private String title;
    private String description;

    private String content;
}
