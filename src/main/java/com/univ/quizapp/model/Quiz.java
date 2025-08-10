package com.univ.quizapp.model;

import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

public class Quiz {
    private String id = UUID.randomUUID().toString();
    private String title;
    private String description;
    private boolean published;
    private List<Question> questions = new ArrayList<>();

    public Quiz() {}

    public String getId() { return id; }
    public void setId(String id) { this.id = id; }
    public String getTitle() { return title; }
    public void setTitle(String title) { this.title = title; }
    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }
    public boolean isPublished() { return published; }
    public void setPublished(boolean published) { this.published = published; }
    public List<Question> getQuestions() { return questions; }
    public void setQuestions(List<Question> questions) { this.questions = questions; }
}
