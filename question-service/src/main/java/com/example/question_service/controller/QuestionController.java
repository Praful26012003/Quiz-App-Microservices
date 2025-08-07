package com.example.question_service.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.example.question_service.dtos.QuestionResponse;
import com.example.question_service.entity.Question;
import com.example.question_service.service.QuestionService;


@RestController
@RequestMapping("/question")
public class QuestionController {

    @Autowired
    QuestionService questionService;

    @GetMapping("")
    public List<Long> getQuestionByCategoryAndNum(@RequestParam String category, @RequestParam(defaultValue = "5") int numQ) {
        return questionService.getQuestionByCategoryAndNum(category, numQ);
    }

    @GetMapping("/{category}")
    public List<Question> getQuestionByCategory(@PathVariable String category) {
        return questionService.getQuestionByCategory(category);
    }

    //get questions based on number of ids
    @PostMapping("")
    public List<Question> getQuestionsByIds(@RequestBody List<Long> ids) {
        return questionService.getQuestionsByIds(ids);
    }

    @PostMapping("/add")
    public Question addQuestion(@RequestBody Question question) {
        return questionService.addQuestion(question);
    }

    @PostMapping("/result")
    public int getScore(@RequestBody List<QuestionResponse> responses) {
        return questionService.calculateScore(responses);
    }

}
