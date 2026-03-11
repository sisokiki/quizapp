package com.souvik.quizapp.controller;

import com.souvik.quizapp.model.Question;
import com.souvik.quizapp.model.QuestionWrapper;
import com.souvik.quizapp.model.Quiz;
import com.souvik.quizapp.model.Response;
import com.souvik.quizapp.service.QuizService;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("quiz")
public class QuizController {
    @Autowired
    QuizService quizService;

    @PostMapping("create")
    public ResponseEntity<String> createQuiz(@RequestParam String category, @RequestParam int numQ, @RequestParam String title) {
        return quizService.createQuiz(category, numQ, title);
    }

    @GetMapping("get/{id}")
    public ResponseEntity<List<QuestionWrapper>> getQuizQuestionById(@PathVariable Integer id){
        return quizService.getQuizQuestionById(id);
    }
    @PostMapping("submit/{id}")
    public ResponseEntity<Integer> submitQuizz(@PathVariable Integer id, @RequestBody List<Response> responses ){
        return quizService.calculateResult(id,responses);
    }
}
