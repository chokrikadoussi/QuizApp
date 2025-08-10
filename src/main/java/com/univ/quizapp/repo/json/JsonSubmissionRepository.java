package com.univ.quizapp.repo.json;

import com.fasterxml.jackson.core.type.TypeReference;
import com.univ.quizapp.model.Submission;
import com.univ.quizapp.repo.SubmissionRepository;
import com.univ.quizapp.repo.storage.JsonStore;

import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

public class JsonSubmissionRepository implements SubmissionRepository {
    private final JsonStore store;
    private final TypeReference<List<Submission>> type = new TypeReference<>(){};

    public JsonSubmissionRepository(Path dataDir) {
        this.store = new JsonStore(dataDir.resolve("submissions.json"));
    }

    @Override public List<Submission> findByQuizId(String quizId) {
        return new ArrayList<>(store.readList(type)).stream()
                .filter(s -> quizId.equals(s.getQuizId()))
                .collect(Collectors.toList());
    }

    @Override public List<Submission> findByStudentId(String studentId) {
        return new ArrayList<>(store.readList(type)).stream()
                .filter(s -> studentId.equals(s.getStudentId()))
                .collect(Collectors.toList());
    }

    @Override public void save(Submission submission) {
        List<Submission> list = new ArrayList<>(store.readList(type));
        list.removeIf(s -> s.getId().equals(submission.getId()));
        list.add(submission);
        store.writeList(list);
    }
}
