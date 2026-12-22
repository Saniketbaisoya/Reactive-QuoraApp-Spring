package com.example.demo.Services;

import java.time.LocalDateTime;

import org.springframework.stereotype.Service;

import com.example.demo.Adapter.QuestionAdapter;
import com.example.demo.DTO.QuestionRequestDTO;
import com.example.demo.DTO.QuestionResponseDTO;
import com.example.demo.Models.Question;
import com.example.demo.Repositories.QuestionRepository;

import lombok.RequiredArgsConstructor;
import reactor.core.publisher.Mono;

@Service
@RequiredArgsConstructor
public class QuestionService implements IQuestionService {

    private final QuestionRepository questionRepository;

    /**
     * Now here kyuki QuestionService is implements from the interface class of QuestionService(IQuestionService)
     * And kyuki uss interface class mai we define the method, so it must be override in the implemented class(QuestionService)
    */
    @Override
    public Mono<QuestionResponseDTO> createQuestion(QuestionRequestDTO questionDto){
        Question question = Question.builder()
                            .title(questionDto.getTitle())
                            .content(questionDto.getContent())
                            .created_at(LocalDateTime.now())
                            .updated_at(LocalDateTime.now())
                            .build();
        

        return questionRepository.save(question)
               .map(QuestionAdapter::ConvertQuestionToQuestionResponseDTO)
               .doOnSuccess(response -> System.out.println("SuccessFully Created the Question !!" + response))
               .doOnError(response -> System.out.println("Error creating Question" + response));
    }
}
