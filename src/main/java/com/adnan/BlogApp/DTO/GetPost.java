package com.adnan.BlogApp.DTO;

import jakarta.persistence.Lob;
import lombok.Data;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;

import java.time.LocalDate;

@Data
public class GetPost {
    private Integer postId;
    private String title;
    private String description;

    private String content;
    private LocalDate createdOn;
    private LocalDate modifiedOn;
}
