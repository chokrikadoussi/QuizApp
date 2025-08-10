package com.univ.quizapp.service;

import com.univ.quizapp.model.Answer;
import com.univ.quizapp.model.Question;
import com.univ.quizapp.model.QuestionType;
import com.univ.quizapp.model.Quiz;
import com.univ.quizapp.model.Submission;

import java.util.HashMap;
import java.util.Map;

public class GradingService {

    /** Compute automatic score for MCQ questions and update submission scores. */
    public void gradeAuto(Quiz quiz, Submission submission) {
        Map<String, Answer> byQ = new HashMap<>();
        for (Answer a : submission.getAnswers()) {
            byQ.put(a.getQuestionId(), a);
        }
        double earned = 0.0;
        double total = 0.0;
        for (Question q : quiz.getQuestions()) {
            total += q.getPoints();
            if (q.getType() == QuestionType.MCQ) {
                Answer a = byQ.get(q.getId());
                if (a != null && a.getSelectedIndex() != null && a.getSelectedIndex().equals(q.getCorrectIndex())) {
                    earned += q.getPoints();
                }
            }
        }
        submission.setScoreAuto(earned);
        submission.setFinalScore(earned + submission.getScoreManual());
    }
}
