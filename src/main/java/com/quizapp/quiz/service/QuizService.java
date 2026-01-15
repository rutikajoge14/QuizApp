package com.quizapp.quiz.service;

import com.quizapp.quiz.model.QuizQuestion;
import com.quizapp.quiz.repository.QuizRepository;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Service
public class QuizService {
    private final QuizRepository quizRepository;

    public QuizService (QuizRepository quizRepository){
        this.quizRepository =quizRepository;
    }

    public List<Map<String,Object>> getQuizQuestions() {
        List<QuizQuestion> questions = quizRepository.findAll();
        List<Map<String, Object>> response = new ArrayList<>();

        for (QuizQuestion q : questions) {
            Map<String, Object> map = new HashMap<>();
            map.put("id", q.getId());
            map.put("question", q.getQuestion());
            map.put("options", List.of(
                    q.getOptionA(),
                    q.getOptionB(),
                    q.getOptionC(),
                    q.getOptionD()
            ));
            response.add(map);
        }
        return response;
    }
    public Map<String ,Integer> submitQuiz(Map<Integer,String> answers){
        int score = 0;
        int total = answers.size();

        for (Map.Entry<Integer, String> entry : answers.entrySet()) {
            QuizQuestion question = quizRepository.findById(entry.getKey());
            if (question.getCorrectOption()
                    .equalsIgnoreCase(entry.getValue())) {
                score++;
            }
        }
        return Map.of(
                "score", score,
                "total", total
        );
    }

    // ADD QUESTION
    public void addQuestion(QuizQuestion question) {
        quizRepository.save(question);
    }
    }

