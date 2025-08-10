package com.univ.quizapp.repo;

import com.univ.quizapp.model.Submission;
import java.util.List;

public interface SubmissionRepository {
    List<Submission> findByQuizId(String quizId);
    List<Submission> findByStudentId(String studentId);
    void save(Submission submission);
}
