package com.example.demo.Adapter;

import com.example.demo.DTO.QuestionResponseDTO;
import com.example.demo.Models.Question;

public class QuestionAdapter {
    
    public static QuestionResponseDTO ConvertQuestionToQuestionResponseDTO(Question question){
        return QuestionResponseDTO.builder()
                .Id(question.getId())
                .title(question.getTitle())
                .content(question.getContent())
                .created_at(question.getCreated_at())
                .build();
    }
}
