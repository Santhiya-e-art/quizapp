package com.example.quizapp;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@CrossOrigin
public class QuizController {

    static class Question {
        public int id;
        public String question;
        public List<String> options;
        public int answer;

        public Question(int id, String question, List<String> options, int answer) {
            this.id = id;
            this.question = question;
            this.options = options;
            this.answer = answer;
        }
    }

    List<Question> questions = new ArrayList<>();

    public QuizController() {

        questions.add(new Question(1,
                "Which language runs in a web browser?",
                Arrays.asList("Java", "C", "Python", "JavaScript"),
                3));

        questions.add(new Question(2,
                "What does CSS stand for?",
                Arrays.asList("Central Style Sheets", "Cascading Style Sheets", "Computer Style Sheets", "Colorful Style Sheets"),
                1));

        questions.add(new Question(3,
                "Which is not a programming language?",
                Arrays.asList("Python", "HTML", "Java", "C++"),
                1));

        questions.add(new Question(4,
                "Which company developed Java?",
                Arrays.asList("Microsoft", "Sun Microsystems", "Google", "Apple"),
                1));

        questions.add(new Question(5,
                "Which symbol is used for comments in Java?",
                Arrays.asList("//", "#", "<!-- -->", "**"),
                0));
    }

    @GetMapping("/questions")
    public List<Question> getQuestions() {
        return questions;
    }

   @PostMapping("/check")
public Map<String, Object> checkAnswer(@RequestParam int id, @RequestParam int ans) {
    Map<String, Object> res = new HashMap<>();

    for (Question q : questions) {
        if (q.id == id) {
            boolean correct = (q.answer == ans);
            res.put("correct", correct);
            res.put("correctAnswer", q.options.get(q.answer));
            return res;
        }
    }

    res.put("correct", false);
    return res;
}
}