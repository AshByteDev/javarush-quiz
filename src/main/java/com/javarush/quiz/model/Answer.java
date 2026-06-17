package com.javarush.quiz.model;

public class Answer {

    private final String text;
    private final String nextStepId;
    private final GameResult result;
    private final String endMessage;

    public Answer(String text, String nextStepId) {
        this(text, nextStepId, GameResult.IN_PROGRESS, null);
    }

    public Answer(String text, GameResult result, String endMessage) {
        this(text, null, result, endMessage);
    }

    private Answer(String text, String nextStepId, GameResult result, String endMessage) {
        this.text = text;
        this.nextStepId = nextStepId;
        this.result = result;
        this.endMessage = endMessage;
    }

    public String getText() {
        return text;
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
