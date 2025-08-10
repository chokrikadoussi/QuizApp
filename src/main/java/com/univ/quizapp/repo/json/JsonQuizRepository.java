package com.univ.quizapp.repo.json;

import com.fasterxml.jackson.core.type.TypeReference;
import com.univ.quizapp.model.Quiz;
import com.univ.quizapp.repo.QuizRepository;
import com.univ.quizapp.repo.storage.JsonStore;

import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public class JsonQuizRepository implements QuizRepository {
    private final JsonStore store;
    private final TypeReference<List<Quiz>> type = new TypeReference<>(){};

    public JsonQuizRepository(Path dataDir) {
        this.store = new JsonStore(dataDir.resolve("quizzes.json"));
    }

    @Override public List<Quiz> findAll() { return new ArrayList<>(store.readList(type)); }

    @Override public Optional<Quiz> findById(String id) {
        return findAll().stream().filter(q -> q.getId().equals(id)).findFirst();
    }

    @Override public void save(Quiz quiz) {
        List<Quiz> list = findAll();
        list.removeIf(q -> q.getId().equals(quiz.getId()));
        list.add(quiz);
        store.writeList(list);
    }

    @Override public void delete(String id) {
        List<Quiz> list = findAll();
        list.removeIf(q -> q.getId().equals(id));
        store.writeList(list);
    }
}
