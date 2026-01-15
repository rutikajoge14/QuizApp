package com.quizapp.quiz.controller;

import com.quizapp.quiz.model.QuizQuestion;
import com.quizapp.quiz.service.QuizService;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/quiz")
public class QuizController {

    private final QuizService service;

        public QuizController(QuizService service) {
            this.service = service;
        }

        @PostMapping("/question")
        public String add(@RequestBody QuizQuestion question) {
            service.addQuestion(question);
            return "Question added";
        }

        @GetMapping("/questions")
        public List<Map<String, Object>> getAll() {
            return service.getQuizQuestions();
        }

        @PostMapping("/submit")
        public Map<String, Integer> submit(
                @RequestBody Map<String, Map<Integer, String>> body) {
            return service.submitQuiz(body.get("answers"));
        }


    }

