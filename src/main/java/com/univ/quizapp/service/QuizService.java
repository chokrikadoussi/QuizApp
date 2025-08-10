package com.univ.quizapp.service;

import com.univ.quizapp.model.Quiz;
import com.univ.quizapp.repo.QuizRepository;

import java.util.List;
import java.util.Objects;

public class QuizService {
    private final QuizRepository repo;

    public QuizService(QuizRepository repo) { this.repo = repo; }

    public List<Quiz> listAll() { return repo.findAll(); }

    public void save(Quiz quiz) {
        Objects.requireNonNull(quiz.getTitle(), "Le titre est obligatoire");
        repo.save(quiz);
    }

    public void publish(String quizId, boolean publish) {
        repo.findById(quizId).ifPresent(q -> { q.setPublished(publish); repo.save(q); });
    }

    public void delete(String id) { repo.delete(id); }
}
