package com.univ.quizapp.repo;

import com.univ.quizapp.model.Quiz;
import java.util.List;
import java.util.Optional;

public interface QuizRepository {
    List<Quiz> findAll();
    Optional<Quiz> findById(String id);
    void save(Quiz quiz);
    void delete(String id);
}
