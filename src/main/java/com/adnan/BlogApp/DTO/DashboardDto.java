package com.adnan.BlogApp.DTO;

import lombok.Data;

import java.time.LocalDate;

@Data

public class DashboardDto {
    private String title;
    private String description; // short description
    private LocalDate createdOn;
}
