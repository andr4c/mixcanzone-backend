package com.demo.mixcanzonebackend.service;

import com.demo.mixcanzonebackend.dto.*;
import lombok.RequiredArgsConstructor;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.bind.annotation.PathVariable;

import com.demo.mixcanzonebackend.entity.AnswerEntity;
import com.demo.mixcanzonebackend.entity.QuestionEntity;
import com.demo.mixcanzonebackend.entity.QuizEntity;
import com.demo.mixcanzonebackend.exceptions.AnswerNotFoundException;
import com.demo.mixcanzonebackend.exceptions.QuestionNotFoundException;
import com.demo.mixcanzonebackend.exceptions.QuizNotFoundException;
import com.demo.mixcanzonebackend.mapper.AnswerMapper;
import com.demo.mixcanzonebackend.mapper.QuestionMapper;
import com.demo.mixcanzonebackend.mapper.QuizMapper;
import com.demo.mixcanzonebackend.repository.AnswerRepository;
import com.demo.mixcanzonebackend.repository.QuestionRepository;
import com.demo.mixcanzonebackend.repository.QuizRepository;

import java.util.*;
import java.util.stream.Collectors;

@RequiredArgsConstructor
@Service
public class QuizService {
    private final QuizRepository quizRepository;
    private final QuizMapper quizMapper;

    private final QuestionRepository questionRepository;
    private final QuestionMapper questionMapper;

    private final AnswerRepository answerRepository;
    private final AnswerMapper answerMapper;

    private final SongService songService;

    public List<QuestionDTO> getAllQuestions() {
        List<QuestionEntity> questions = questionRepository.findAll();

        return questions.stream()
                .map(questionMapper::entityToDTO)
                .toList();
    }

    public List<AnswerDTO> getQuestionAnswers(Long questionId) throws QuestionNotFoundException {
        QuestionEntity question = questionRepository.findById(questionId)
                .orElseThrow(() -> QuestionNotFoundException.createWith(questionId));

        List<AnswerEntity> answers = question.getAnswers();

        return answers.stream()
                .map(answerMapper::entityToDTO)
                .toList();
    }

    public void addQuestion(QuestionDTO questionDTO) {
        QuestionEntity question = questionMapper.dtoToEntity(questionDTO);

        questionRepository.save(question);
    }

    public void addAnswer(AnswerDTO answerDTO) {
        AnswerEntity answer = answerMapper.dtoToEntity(answerDTO);

        answerRepository.save(answer);
    }

    public void addQuiz(QuizDTO quizDTO) {
        QuizEntity quiz = quizMapper.dtoToEntity(quizDTO);
        quizRepository.save(quiz);
    }

    public QuizDTO getQuiz(Long id) throws QuizNotFoundException {
        QuizEntity quiz = quizRepository.findById(id)
                .orElseThrow(() -> QuizNotFoundException.createWith(id));

        return quizMapper.entityToDTO(quiz);
    }

    public void addQuestionToQuiz(Long quizId, Long questionId)
            throws QuestionNotFoundException, QuizNotFoundException {
        QuizEntity quiz = quizRepository.findById(quizId)
                .orElseThrow(() -> QuizNotFoundException.createWith(quizId));

        QuestionEntity question = questionRepository.findById(questionId)
                .orElseThrow(() -> QuestionNotFoundException.createWith(questionId));

        question.setQuiz(quiz);
        questionRepository.save(question);
    }

    public void addAnswerToQuestion(@PathVariable Long questionId, @PathVariable Long answerId)
            throws QuestionNotFoundException, AnswerNotFoundException {
        QuestionEntity question = questionRepository.findById(questionId)
                .orElseThrow(() -> QuestionNotFoundException.createWith(questionId));

        AnswerEntity answer = answerRepository.findById(answerId)
                .orElseThrow(() -> AnswerNotFoundException.createWith(answerId));

        answer.setQuestion(question);
        answerRepository.save(answer);
    }

    @Transactional(readOnly = true)
    public List<SongDTO> evaluateQuizAndRecommendSongs(Long quizId, List<UserAnswerDTO> userAnswers)
            throws QuizNotFoundException {

        QuizDTO quiz = getQuiz(quizId);

        Map<Long, QuestionDTO> questionMap = quiz.getQuestions().stream()
                .collect(Collectors.toMap(QuestionDTO::getId, q -> q));

        Set<String> uniqueTags = new HashSet<>();

        for (UserAnswerDTO ua : userAnswers) {
            QuestionDTO question = questionMap.get(ua.getQuestionId());
            if (question == null)
                continue;

            Map<Long, AnswerDTO> answerMap = question.getAnswers().stream()
                    .collect(Collectors.toMap(AnswerDTO::getId, a -> a));

            AnswerDTO answer = answerMap.get(ua.getAnswerId());
            if (answer != null && answer.getGenreTag() != null) {
                uniqueTags.add(answer.getGenreTag());
            }
        }

        List<SongDTO> playlist = new ArrayList<>();
        for (String tag : uniqueTags) {
            playlist.addAll(songService.getSongsByGenre(tag));
        }

        return playlist;
    }

}
