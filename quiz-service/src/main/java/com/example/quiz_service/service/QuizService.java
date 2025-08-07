package com.example.quiz_service.service;

import java.util.ArrayList;
import java.util.List;

import org.springframework.stereotype.Service;

import com.example.quiz_service.dao.QuizDAO;
import com.example.quiz_service.dtos.Question;
import com.example.quiz_service.dtos.QuestionResponse;
import com.example.quiz_service.dtos.QuestionWrapper;
import com.example.quiz_service.dtos.QuizWrapper;
import com.example.quiz_service.dtos.ResultDTO;
import com.example.quiz_service.entity.Quiz;
import com.example.quiz_service.feign.QuestionInterface;

@Service
public class QuizService {

    QuizDAO quizDAO;
    QuestionInterface questionInterface;

    public QuizService(QuizDAO quizDAO, QuestionInterface questionInterface) {
        this.quizDAO = quizDAO;
        this.questionInterface = questionInterface;
    }

    public void createQuiz(String title, String category, int numQ) {
        List<Long> ids = questionInterface.getQuestionByCategoryAndNum(category, numQ);
        Quiz quiz = new Quiz();
        quiz.setTitle(title);
        quiz.setIds(ids);

        quizDAO.save(quiz);
    }

    public QuizWrapper getQuiz(Long id) {
        Quiz quiz = quizDAO.findById(id).get();
        List<Long> ids = quiz.getIds();
        List<Question> questions = questionInterface.getQuestionsByIds(ids);
        List<QuestionWrapper> questionWrappers = new ArrayList<>();

        for(Question q : questions) {
            QuestionWrapper qeQuestionWrapper = new QuestionWrapper(q.getId(), q.getQuestion(), q.getCategory(), q.getOption1(), q.getOption2(), q.getOption3(), q.getOption4());
            questionWrappers.add(qeQuestionWrapper);
        }
        QuizWrapper quizWrapper = new QuizWrapper();
        quizWrapper.setId(quiz.getId());
        quizWrapper.setTitle(quiz.getTitle());
        quizWrapper.setQuestions(questionWrappers);

        return quizWrapper;
    }

    public ResultDTO fetchResult(List<QuestionResponse> questionResponses, Long id) {
        Quiz quiz = quizDAO.findById(id).get();
        List<Long> ids = quiz.getIds();
        List<Question> questions = questionInterface.getQuestionsByIds(ids);
        int correct = questionInterface.getScore(questionResponses);
        
        ResultDTO resultDTO = new ResultDTO();
        resultDTO.setQuizId(quiz.getId());
        resultDTO.setTilte(quiz.getTitle());
        resultDTO.setCorrectQuestion(correct);
        resultDTO.setTotalQuestion(questions.size());
        return resultDTO;
    }

}
