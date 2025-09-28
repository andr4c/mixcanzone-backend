package com.demo.mixcanzonebackend.controller;

import com.demo.mixcanzonebackend.dto.*;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import com.demo.mixcanzonebackend.service.QuizService;
import com.demo.mixcanzonebackend.exceptions.AnswerNotFoundException;
import com.demo.mixcanzonebackend.exceptions.QuestionNotFoundException;
import com.demo.mixcanzonebackend.exceptions.QuizNotFoundException;

import java.util.List;

@RequiredArgsConstructor
@RequestMapping("/api")
@RestController
public class QuizController {
    private final QuizService quizService;

    @GetMapping("/admin/questions")
    public List<QuestionDTO> getAllQuestions() {
        return quizService.getAllQuestions();
    }

    @GetMapping("/user/answers/{questionId}")
    public List<AnswerDTO> getQuestionAnswers(@PathVariable Long questionId) throws QuestionNotFoundException {
        return quizService.getQuestionAnswers(questionId);
    }

    @PostMapping("/admin/question")
    public void addQuestion(@RequestBody QuestionDTO question) {
        quizService.addQuestion(question);
    }

    @PostMapping("/admin/answer")
    public void addAnswer(@RequestBody AnswerDTO answer) {
        quizService.addAnswer(answer);
    }

    @PostMapping("/admin/quiz")
    public void addQuiz(QuizDTO quiz) {
        quizService.addQuiz(quiz);
    }

    @GetMapping("/user/quiz/{id}")
    public QuizDTO getQuiz(@PathVariable Long id) throws QuizNotFoundException {
        return quizService.getQuiz(id);
    }

    @PostMapping("/admin/{quizId}/question/{questionId}")
    public void addQuestionToQuiz(@PathVariable Long quizId, @PathVariable Long questionId)
            throws QuestionNotFoundException, QuizNotFoundException {
        quizService.addQuestionToQuiz(quizId, questionId);
    }

    @PostMapping("/admin/{questionId}/answer/{answerId}")
    public void addAnswerToQuestion(@PathVariable Long questionId, @PathVariable Long answerId)
            throws QuestionNotFoundException, AnswerNotFoundException {
        quizService.addAnswerToQuestion(questionId, answerId);
    }

    @PostMapping("/user/quiz/{quizId}/submit")
    public List<SongDTO> submitQuiz(
            @PathVariable Long quizId,
            @RequestBody List<UserAnswerDTO> userAnswers) throws QuizNotFoundException {
        return quizService.evaluateQuizAndRecommendSongs(quizId, userAnswers);
    }

}
