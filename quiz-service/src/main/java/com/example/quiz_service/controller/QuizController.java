package com.example.quiz_service.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.example.quiz_service.dtos.QuestionResponse;
import com.example.quiz_service.dtos.QuizWrapper;
import com.example.quiz_service.dtos.ResultDTO;
import com.example.quiz_service.service.QuizService;


@RestController
@RequestMapping("/quiz")
public class QuizController {
    @Autowired
    QuizService quizService;

    @GetMapping("/{id}")
    public QuizWrapper getQuiz(@PathVariable Long id) {
        return quizService.getQuiz(id);
    }

    @PostMapping("/create")
    public String createQuiz(@RequestParam String title, @RequestParam String category, @RequestParam int numQ) {
        quizService.createQuiz(title, category, numQ);
        return "Quiz has been created Successfully";
    }

    @PostMapping("/submit/{id}")
    public ResultDTO fetchResult(@RequestBody List<QuestionResponse> questionResponses, @PathVariable Long id) {
        return quizService.fetchResult(questionResponses, id);
    }
}
