package com.javarush.quiz.quest;

import com.javarush.quiz.model.Question;

public interface Quest {

    Question getQuestion(String stepId);

    String getStartStepId();
}
