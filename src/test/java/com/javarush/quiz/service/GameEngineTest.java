package com.javarush.quiz.service;

import com.javarush.quiz.model.GameResult;
import com.javarush.quiz.model.Question;
import com.javarush.quiz.quest.PirateQuest;
import org.junit.Before;
import org.junit.Test;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertNotNull;
import static org.junit.Assert.assertTrue;

public class GameEngineTest {

    private GameEngine engine;

    @Before
    public void setUp() {
        engine = new GameEngine(new PirateQuest());
    }

    @Test
    public void startStepIsFirstQuestion() {
        assertEquals("1", engine.getStartStepId());
        Question question = engine.getQuestion("1");
        assertNotNull(question);
        assertEquals(3, question.getAnswers().size());
    }

    @Test
    public void moveGoesToNextStep() {
        StepResult result = engine.makeMove("1", 0);
        assertFalse(result.isGameOver());
        assertEquals("2", result.getNextStepId());
    }

    @Test
    public void gameEndsOnDepthFive() {
        StepResult step = engine.makeMove("1", 0);
        step = engine.makeMove(step.getNextStepId(), 0);
        step = engine.makeMove(step.getNextStepId(), 0);

        assertFalse(step.isGameOver());
        assertEquals("8", step.getNextStepId());

        StepResult end = engine.makeMove("8", 0);
        assertTrue(end.isGameOver());
        assertEquals(GameResult.LOSE, end.getResult());
    }



    @Test
    public void badAnswerIndexEndsGame() {
        StepResult result = engine.makeMove("1", 99);
        assertTrue(result.isGameOver());
        assertEquals(GameResult.LOSE, result.getResult());
    }

    @Test
    public void isGameOverWorks() {
        assertFalse(engine.isGameOver(GameResult.IN_PROGRESS));
        assertTrue(engine.isGameOver(GameResult.WIN));
    }
}
