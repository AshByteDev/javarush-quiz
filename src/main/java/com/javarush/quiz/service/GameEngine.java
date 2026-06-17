package com.javarush.quiz.service;

import com.javarush.quiz.model.Answer;
import com.javarush.quiz.model.GameResult;
import com.javarush.quiz.model.Question;
import com.javarush.quiz.quest.Quest;

public class GameEngine {

    private final Quest quest;

    public GameEngine(Quest quest) {
        this.quest = quest;
    }

    public String getStartStepId() {
        return quest.getStartStepId();
    }

    public Question getQuestion(String stepId) {
        return quest.getQuestion(stepId);
    }

    public StepResult makeMove(String stepId, int answerIndex) {
        Question question = quest.getQuestion(stepId);
        if (question == null) {
            return StepResult.gameOver(GameResult.LOSE, "Что-то пошло не так. Корабль потерял курс.");
        }

        if (answerIndex < 0 || answerIndex >= question.getAnswers().size()) {
            return StepResult.gameOver(GameResult.LOSE, "Неверный приказ капитана. Экипаж в замешательстве.");
        }

        Answer answer = question.getAnswers().get(answerIndex);
        if (answer.isGameOver()) {
            return StepResult.gameOver(answer.getResult(), answer.getEndMessage());
        }
        return StepResult.nextStep(answer.getNextStepId());
    }

    public boolean isGameOver(GameResult result) {
        return result != GameResult.IN_PROGRESS;
    }
}
