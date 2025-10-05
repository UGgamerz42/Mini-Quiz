package com.example.quiz.web;

import com.example.quiz.domain.Option;
import com.example.quiz.domain.Question;
import com.example.quiz.repo.QuestionRepository;
import com.example.quiz.web.dto.Dtos.QuestionDto;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/admin/questions")
@PreAuthorize("hasRole('ADMIN')")
public class AdminQuestionController {
    private final QuestionRepository repo;
    public AdminQuestionController(QuestionRepository repo) { this.repo = repo; }

    public record OptionIn(String text, boolean correct) {}
    public record CreateOrUpdateQuestionIn(String text, String topic, String difficulty, List<OptionIn> options) {}

    @GetMapping
    public List<QuestionDto> list() { return repo.findAll().stream().map(QuestionDto::fromEntity).toList(); }

    @PostMapping
    @Transactional
    public QuestionDto create(@Valid @RequestBody CreateOrUpdateQuestionIn in) {
        Question q = new Question();
        q.setText(in.text());
        q.setTopic(in.topic());
        q.setDifficulty(in.difficulty());
        for (OptionIn oi : in.options()) {
            Option o = new Option();
            o.setText(oi.text());
            o.setCorrect(oi.correct());
            o.setQuestion(q);
            q.getOptions().add(o);
        }
        return QuestionDto.fromEntity(repo.save(q));
    }

    @PutMapping("/{id}")
    @Transactional
    public ResponseEntity<QuestionDto> update(@PathVariable Long id, @Valid @RequestBody CreateOrUpdateQuestionIn in) {
        return repo.findById(id)
            .map(existing -> {
                existing.setText(in.text());
                existing.setTopic(in.topic());
                existing.setDifficulty(in.difficulty());
                existing.getOptions().clear();
                for (OptionIn oi : in.options()) {
                    Option o = new Option();
                    o.setText(oi.text());
                    o.setCorrect(oi.correct());
                    o.setQuestion(existing);
                    existing.getOptions().add(o);
                }
                return ResponseEntity.ok(QuestionDto.fromEntity(repo.save(existing)));
            }).orElse(ResponseEntity.notFound().build());
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        if (!repo.existsById(id)) return ResponseEntity.notFound().build();
        repo.deleteById(id);
        return ResponseEntity.noContent().build();
    }
}

