package com.example.question_service.service;

import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.question_service.dao.QuestionDAO;
import com.example.question_service.dtos.QuestionResponse;
import com.example.question_service.entity.Question;

@Service
public class QuestionService {

    @Autowired
    QuestionDAO questionDAO;

    public Question addQuestion(Question question) {
       return questionDAO.save(question);
    }

    public List<Long> getQuestionByCategoryAndNum(String category, int numQ) {
        List<Question> questions = questionDAO.findQuestionByCategory(category, numQ);
        List<Long> ids = new ArrayList<>();
        for(Question q : questions) {
            ids.add(q.getId());
        }
        return ids;
    }

    public List<Question> getQuestionByCategory(String category) {
        return questionDAO.findByCategory(category);
    }

    public List<Question> getQuestionsByIds(List<Long> ids) {
       List<Question> questions = new ArrayList<>();
       for(Long id : ids) {
            questions.add(questionDAO.findById(id).get());
       }
       return questions;
    }

    public int calculateScore(List<QuestionResponse> responses) {
        int correct = 0;
        for(QuestionResponse r : responses) {
            Long id = r.getId();
            String correctAnswer = questionDAO.findById(id).get().getCorrectAnswer();
            if(r.getAnswer().equals(correctAnswer))
                correct++;
        }
        return correct;
    }
}
