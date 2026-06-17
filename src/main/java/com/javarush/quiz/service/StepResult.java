package com.javarush.quiz.service;

import com.javarush.quiz.model.Answer;
import com.javarush.quiz.model.GameResult;
import com.javarush.quiz.model.Question;

public class StepResult {

    private final String nextStepId;
    private final GameResult result;
    private final String endMessage;

    private StepResult(String nextStepId, GameResult result, String endMessage) {
        this.nextStepId = nextStepId;
        this.result = result;
        this.endMessage = endMessage;
    }

    public static StepResult nextStep(String stepId) {
        return new StepResult(stepId, GameResult.IN_PROGRESS, null);
    }

    public static StepResult gameOver(GameResult result, String endMessage) {
        return new StepResult(null, result, endMessage);
    }

    public String getNextStepId() {
        return nextStepId;
    }

    public GameResult getResult() {
        return result;
    }

    public String getEndMessage() {
        return endMessage;
    }

    public boolean isGameOver() {
        return result != GameResult.IN_PROGRESS;
    }
}
