package com.example.quiz.service;

import com.example.quiz.domain.*;
import com.example.quiz.repo.*;
import com.example.quiz.web.dto.Dtos.AttemptDto;
import com.example.quiz.web.dto.Dtos.EvaluationResult;
import org.springframework.stereotype.Service;

import java.util.*;

@Service
public class QuizService {
    private final QuestionRepository repo;

    public QuizService(QuestionRepository repo) { this.repo = repo; }

    public List<Question> getRandomQuestions(int n) {
        List<Question> all = repo.findAll();
        Collections.shuffle(all);
        return all.stream().limit(n).toList();
    }

    public EvaluationResult evaluateAttempt(AttemptDto attempt) {
        Map<Long, Long> answers = attempt.getAnswers();
        if (answers == null || answers.isEmpty()) return new EvaluationResult(0, 0);
        List<Question> qs = repo.findAllById(answers.keySet());
        int correct = 0;
        for (Question q : qs) {
            Long chosen = answers.get(q.getId());
            boolean isCorrect = q.getOptions().stream()
                .filter(o -> Objects.equals(o.getId(), chosen))
                .findFirst().map(Option::isCorrect).orElse(false);
            if (isCorrect) correct++;
        }
        return new EvaluationResult(correct, answers.size());
    }
}

