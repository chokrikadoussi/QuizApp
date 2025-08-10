package com.univ.quizapp.service;

import com.univ.quizapp.model.Submission;
import com.univ.quizapp.repo.SubmissionRepository;

import java.util.List;

public class SubmissionService {
    private final SubmissionRepository repo;

    public SubmissionService(SubmissionRepository repo) { this.repo = repo; }

    public void save(Submission submission) { repo.save(submission); }
    public List<Submission> byQuiz(String quizId) { return repo.findByQuizId(quizId); }
    public List<Submission> byStudent(String studentId) { return repo.findByStudentId(studentId); }
}
