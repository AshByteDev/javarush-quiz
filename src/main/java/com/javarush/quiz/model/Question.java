package com.javarush.quiz.model;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class Question {

    private final String id;
    private final String text;
    private final List<Answer> answers;

    public Question(String id, String text) {
        this.id = id;
        this.text = text;
        this.answers = new ArrayList<Answer>();
    }

    public String getId() {
        return id;
    }

    public String getText() {
        return text;
    }

    public List<Answer> getAnswers() {
        return Collections.unmodifiableList(answers);
    }

    public void addAnswer(Answer answer) {
        answers.add(answer);
    }
}
