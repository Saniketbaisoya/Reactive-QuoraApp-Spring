package com.example.demo.Models;

import java.time.LocalDateTime;

import org.springframework.data.annotation.CreatedDate;
import org.springframework.data.annotation.Id;
import org.springframework.data.annotation.LastModifiedDate;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.RequiredArgsConstructor;

@Data
@Builder
@AllArgsConstructor
@RequiredArgsConstructor
public class Question {
    
    @Id
    private String Id;

    @NotBlank(message = "Title is required")
    @Size(min = 10, max = 100, message = "Size of the title in between 10 to 100 words")
    private String Title;

    @NotBlank(message = "Content is required")
    @Size(min = 10, max = 1000, message = "Size of Content in between 10 to 1000 words")
    private String Content;

    @CreatedDate
    private LocalDateTime created_at;

    @LastModifiedDate
    private LocalDateTime updated_at;
}
