package com.example.quiz.web.dto;

import com.example.quiz.domain.Option;
import com.example.quiz.domain.Question;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class Dtos {
    public static class OptionDto {
        private Long id;
        private String text;

        public OptionDto() {}
        public OptionDto(Long id, String text) { this.id = id; this.text = text; }
        public static OptionDto fromEntity(Option o) { return new OptionDto(o.getId(), o.getText()); }
        public Long getId() { return id; }
        public String getText() { return text; }
    }

    public static class QuestionDto {
        private Long id;
        private String text;
        private List<OptionDto> options = new ArrayList<>();

        public QuestionDto() {}
        public QuestionDto(Long id, String text, List<OptionDto> options) {
            this.id = id; this.text = text; this.options = options;
        }
        public static QuestionDto fromEntity(Question q) {
            List<OptionDto> opts = q.getOptions().stream().map(OptionDto::fromEntity).collect(Collectors.toList());
            return new QuestionDto(q.getId(), q.getText(), opts);
        }
        public Long getId() { return id; }
        public String getText() { return text; }
        public List<OptionDto> getOptions() { return options; }
    }

    public static class AttemptDto {
        private Map<Long, Long> answers;
        public AttemptDto() {}
        public AttemptDto(Map<Long, Long> answers) { this.answers = answers; }
        public Map<Long, Long> getAnswers() { return answers; }
    }

    public static class EvaluationResult {
        private int correct;
        private int total;
        public EvaluationResult() {}
        public EvaluationResult(int correct, int total) { this.correct = correct; this.total = total; }
        public int getCorrect() { return correct; }
        public int getTotal() { return total; }
    }
}

