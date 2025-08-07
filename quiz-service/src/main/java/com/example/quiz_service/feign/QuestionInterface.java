package com.example.quiz_service.feign;

import java.util.List;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestParam;

import com.example.quiz_service.dtos.Question;
import com.example.quiz_service.dtos.QuestionResponse;

@FeignClient("QUESTION-SERVICE")
public interface QuestionInterface {
    @GetMapping("/question")
    public List<Long> getQuestionByCategoryAndNum(@RequestParam String category, @RequestParam(defaultValue = "5") int numQ);

    @PostMapping("/question")
    public List<Question> getQuestionsByIds(@RequestBody List<Long> ids);

    @PostMapping("/question/result")
    public int getScore(@RequestBody List<QuestionResponse> responses);
}
