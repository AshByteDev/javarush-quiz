package com.javarush.quiz.service;

import com.javarush.quiz.model.GameResult;
import com.javarush.quiz.model.PlayerInfo;

import javax.servlet.http.HttpSession;

public class SessionHelper {

    public static final String PLAYER_KEY = "player";

    public PlayerInfo getPlayer(HttpSession session) {
        PlayerInfo player = (PlayerInfo) session.getAttribute(PLAYER_KEY);
        if (player == null) {
            player = new PlayerInfo();
            session.setAttribute(PLAYER_KEY, player);
        }
        return player;
    }

    public void startNewGame(PlayerInfo player, String startStepId) {
        player.setCurrentStepId(startStepId);
        player.setLastResult(GameResult.IN_PROGRESS);
        player.setEndMessage(null);
    }

    public void restartGame(PlayerInfo player, String startStepId) {
        startNewGame(player, startStepId);
    }

    public void saveMoveResult(PlayerInfo player, StepResult stepResult) {
        if (stepResult.isGameOver()) {
            player.setLastResult(stepResult.getResult());
            player.setEndMessage(stepResult.getEndMessage());
            player.setCurrentStepId(null);
        } else {
            player.setCurrentStepId(stepResult.getNextStepId());
            player.setLastResult(GameResult.IN_PROGRESS);
            player.setEndMessage(null);
        }
    }
}
