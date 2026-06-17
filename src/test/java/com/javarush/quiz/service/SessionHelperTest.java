package com.javarush.quiz.service;

import com.javarush.quiz.model.GameResult;
import com.javarush.quiz.model.PlayerInfo;
import org.junit.Before;
import org.junit.Test;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertNull;

public class SessionHelperTest {

    private SessionHelper sessionHelper;
    private PlayerInfo player;

    @Before
    public void setUp() {
        sessionHelper = new SessionHelper();
        player = new PlayerInfo();
        player.setName("Джек");
    }

    @Test
    public void startNewGameSetsFirstStep() {
        sessionHelper.startNewGame(player, "1");

        assertEquals("1", player.getCurrentStepId());
        assertEquals(GameResult.IN_PROGRESS, player.getLastResult());
        assertNull(player.getEndMessage());
    }

    @Test
    public void restartStartsNewGame() {
        sessionHelper.startNewGame(player, "1");
        sessionHelper.restartGame(player, "1");

        assertEquals("1", player.getCurrentStepId());
        assertEquals(GameResult.IN_PROGRESS, player.getLastResult());
    }

    @Test
    public void saveMoveResultOnWin() {
        sessionHelper.startNewGame(player, "1");
        StepResult stepResult = StepResult.gameOver(GameResult.WIN, "Победа!");

        sessionHelper.saveMoveResult(player, stepResult);

        assertNull(player.getCurrentStepId());
        assertEquals(GameResult.WIN, player.getLastResult());
        assertEquals("Победа!", player.getEndMessage());
    }

    @Test
    public void saveMoveResultOnNextStep() {
        sessionHelper.startNewGame(player, "1");
        StepResult stepResult = StepResult.nextStep("2");

        sessionHelper.saveMoveResult(player, stepResult);

        assertEquals("2", player.getCurrentStepId());
        assertEquals(GameResult.IN_PROGRESS, player.getLastResult());
    }
}
