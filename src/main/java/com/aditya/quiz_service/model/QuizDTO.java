package com.aditya.quiz_service.model;

import lombok.Data;

@Data
public class QuizDTO {

    String category;
    Integer numOfQuestions;
    String title;
}
