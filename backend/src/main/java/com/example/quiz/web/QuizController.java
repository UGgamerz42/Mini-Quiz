package com.example.quiz.web;

import com.example.quiz.service.QuizService;
import com.example.quiz.web.dto.Dtos.*;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/quiz")
public class QuizController {
    private final QuizService service;
    public QuizController(QuizService service) { this.service = service; }

    @GetMapping("/{count}")
    public List<QuestionDto> getQuiz(@PathVariable int count) {
        return service.getRandomQuestions(count).stream().map(QuestionDto::fromEntity).toList();
    }

    @PostMapping("/evaluate")
    public EvaluationResult evaluate(@RequestBody AttemptDto attempt) {
        return service.evaluateAttempt(attempt);
    }
}

