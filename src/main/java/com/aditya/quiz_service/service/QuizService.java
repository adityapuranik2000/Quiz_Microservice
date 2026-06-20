package com.aditya.quiz_service.service;


import com.aditya.quiz_service.Feign.QuestionInterface;
import com.aditya.quiz_service.dao.QuizDao;
import com.aditya.quiz_service.model.QuestionWrapper;
import com.aditya.quiz_service.model.Quiz;
import com.aditya.quiz_service.model.Response;
import org.aspectj.weaver.patterns.TypePatternQuestions;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Service
public class QuizService {

    @Autowired
    QuizDao quizDao;

    @Autowired
    QuestionInterface questionInterface;


    public ResponseEntity<String> createQuiz(String category, int numQ, String title) {

        List<Integer> questions = questionInterface.generateQuestionsForQuiz(category,numQ).getBody();

        Quiz quiz = new Quiz();
        quiz.setQuestionIds(questions);
        quiz.setTitle(title);
        quizDao.save(quiz);

        return new ResponseEntity<>("Success", HttpStatus.CREATED);

    }

    public ResponseEntity<List<QuestionWrapper>> getQuizQuestions(Integer id) {
        Quiz quiz = quizDao.findById(id).get();
        ResponseEntity<List<QuestionWrapper>> questionIds = questionInterface.getQuestionsWithIds(quiz.getQuestionIds());
        return  questionIds;
    }

    public ResponseEntity<Integer> calculateResult(Integer id, List<Response> responses) {
        ResponseEntity<Integer> score = questionInterface.getScore(responses);
        return score;
    }
}
