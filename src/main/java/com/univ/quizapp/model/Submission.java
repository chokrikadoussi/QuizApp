package com.univ.quizapp.model;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

public class Submission {
    private String id = UUID.randomUUID().toString();
    private String quizId;
    private String studentId;
    private List<Answer> answers = new ArrayList<>();
    private double scoreAuto;
    private double scoreManual;
    private double finalScore;
    private LocalDateTime submittedAt = LocalDateTime.now();

    public String getId() { return id; }
    public void setId(String id) { this.id = id; }
    public String getQuizId() { return quizId; }
    public void setQuizId(String quizId) { this.quizId = quizId; }
    public String getStudentId() { return studentId; }
    public void setStudentId(String studentId) { this.studentId = studentId; }
    public List<Answer> getAnswers() { return answers; }
    public void setAnswers(List<Answer> answers) { this.answers = answers; }
    public double getScoreAuto() { return scoreAuto; }
    public void setScoreAuto(double scoreAuto) { this.scoreAuto = scoreAuto; }
    public double getScoreManual() { return scoreManual; }
    public void setScoreManual(double scoreManual) { this.scoreManual = scoreManual; }
    public double getFinalScore() { return finalScore; }
    public void setFinalScore(double finalScore) { this.finalScore = finalScore; }
    public LocalDateTime getSubmittedAt() { return submittedAt; }
    public void setSubmittedAt(LocalDateTime submittedAt) { this.submittedAt = submittedAt; }
}
