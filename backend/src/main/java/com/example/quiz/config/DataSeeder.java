package com.example.quiz.config;

import com.example.quiz.domain.*;
import com.example.quiz.repo.QuestionRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.util.List;

@Configuration
public class DataSeeder {
    @Bean
    CommandLineRunner seed(QuestionRepository repo) {
        return args -> {
            if (repo.count() > 0) return;

            Question q1 = new Question();
            q1.setText("What is 2 + 2?");
            q1.setTopic("Math");
            q1.setDifficulty("EASY");

            Option a = new Option(); a.setText("3"); a.setCorrect(false); a.setQuestion(q1);
            Option b = new Option(); b.setText("4"); b.setCorrect(true);  b.setQuestion(q1);
            Option c = new Option(); c.setText("5"); c.setCorrect(false); c.setQuestion(q1);
            q1.getOptions().addAll(List.of(a,b,c));

            Question q2 = new Question();
            q2.setText("Capital of France?");
            q2.setTopic("Geography");
            q2.setDifficulty("EASY");

            Option a2 = new Option(); a2.setText("Berlin"); a2.setCorrect(false); a2.setQuestion(q2);
            Option b2 = new Option(); b2.setText("Paris");  b2.setCorrect(true);  b2.setQuestion(q2);
            Option c2 = new Option(); c2.setText("Rome");   c2.setCorrect(false); c2.setQuestion(q2);
            q2.getOptions().addAll(List.of(a2,b2,c2));

            repo.saveAll(List.of(q1, q2));
        };
    }
}

