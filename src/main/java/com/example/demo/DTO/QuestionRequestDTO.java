package com.example.demo.DTO;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.RequiredArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor

public class QuestionRequestDTO {
    
    @NotBlank(message = "Title is Required")
    @Size(min = 10, max = 100, message = "Size of Title in between 10 to 100 words")
    private String title;

    @NotBlank(message = "Content is Required")
    @Size(min = 10, max = 1000, message = "Size of the content in between 10 to 1000 words")
    private String Content;
}
