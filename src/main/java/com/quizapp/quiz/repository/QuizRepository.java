package com.quizapp.quiz.repository;

import com.quizapp.quiz.model.QuizQuestion;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

import javax.swing.tree.RowMapper;
import java.util.List;

@Repository
public class QuizRepository {

    private final JdbcTemplate jdbc;

        public QuizRepository(JdbcTemplate jdbc) {
            this.jdbc = jdbc;
        }

        public void save(QuizQuestion question) {
            jdbc.update("INSERT INTO quiz_question (question, option_a, option_b, option_c, option_d, correct_option) VALUES (?,?,?,?,?,?)",
                    question.getQuestion(),
                    question.getOptionA(),
                    question.getOptionB(),
                    question.getOptionC(),
                    question.getOptionD(),
                    question.getCorrectOption()
            );
        }

        public List<QuizQuestion> findAll() {
            return jdbc.query(
                    "SELECT * FROM quiz_question",
                    (rs, rowNum) -> new QuizQuestion(
                            rs.getInt("id"),
                            rs.getString("question"),
                            rs.getString("option_a"),
                            rs.getString("option_b"),
                            rs.getString("option_c"),
                            rs.getString("option_d"),
                            rs.getString("correct_option")
                    )
            );
        }

        public QuizQuestion findById(int id) {
            return jdbc.queryForObject(
                    "SELECT * FROM quiz_question WHERE id=?",
                    new Object[]{id},
                    (rs, rowNum) -> new QuizQuestion(
                            rs.getInt("id"),
                            rs.getString("question"),
                            rs.getString("option_a"),
                            rs.getString("option_b"),
                            rs.getString("option_c"),
                            rs.getString("option_d"),
                            rs.getString("correct_option")
                    )
            );
        }
    }
