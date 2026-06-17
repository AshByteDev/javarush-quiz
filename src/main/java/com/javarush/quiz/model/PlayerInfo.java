package com.javarush.quiz.model;

public class PlayerInfo {

    private String name;
    private String currentStepId;
    private GameResult lastResult;
    private String endMessage;

    public PlayerInfo() {
        this.currentStepId = null;
        this.lastResult = GameResult.IN_PROGRESS;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getCurrentStepId() {
        return currentStepId;
    }

    public void setCurrentStepId(String currentStepId) {
        this.currentStepId = currentStepId;
    }

    public GameResult getLastResult() {
        return lastResult;
    }

    public void setLastResult(GameResult lastResult) {
        this.lastResult = lastResult;
    }

    public String getEndMessage() {
        return endMessage;
    }

    public void setEndMessage(String endMessage) {
        this.endMessage = endMessage;
    }
}
