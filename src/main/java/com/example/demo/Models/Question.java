package com.example.demo.Models;

import org.springframework.data.annotation.Id;

import lombok.Data;

@Data
public class Question {
    
    @Id
    String Id;

    String Question;
}
