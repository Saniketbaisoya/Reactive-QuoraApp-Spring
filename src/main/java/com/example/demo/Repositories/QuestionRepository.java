package com.example.demo.Repositories;

import org.springframework.data.mongodb.repository.ReactiveMongoRepository;
import org.springframework.stereotype.Repository;

import com.example.demo.Models.Question;


// import reactor.core.publisher.Flux;
// import reactor.core.publisher.Mono;


@Repository
public interface QuestionRepository extends ReactiveMongoRepository<Question, String>{

    // mtlb author ki id dekr sare set of records of Questions ko fetch krna hai, author id dekr
    // now more than one record so use Flux so that the set of Questions can give in stream source of data to service

    // Flux<Question> findByAuthorId(String id);

    // mtlb yha hm count kr rhe hai, count related document means one record
    // use Mono so that one record can give in one stream source of data
    // Mono<Question> countAuthorById(String id);
    
}
