package com.example.demo.Services;

import org.springframework.stereotype.Service;

import com.example.demo.DTO.QuestionRequestDTO;
import com.example.demo.DTO.QuestionResponseDTO;
import com.example.demo.Models.Question;


import reactor.core.publisher.Mono;


@Service
public interface IQuestionService {

    public Mono<QuestionResponseDTO> createQuestion(QuestionRequestDTO questionDto);
}