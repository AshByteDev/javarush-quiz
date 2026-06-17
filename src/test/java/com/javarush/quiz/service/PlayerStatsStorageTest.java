package com.javarush.quiz.service;

import org.junit.Before;
import org.junit.Test;

import java.io.File;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertTrue;

public class PlayerStatsStorageTest {

    private File testFile;
    private PlayerStatsStorage storage;

    @Before
    public void setUp() {
        testFile = new File(System.getProperty("java.io.tmpdir"), "quiz-test-players.json");
        if (testFile.exists()) {
            testFile.delete();
        }
        storage = new PlayerStatsStorage(testFile);
    }

    @Test
    public void firstGameShowsZero() {
        storage.addGame("Джек");
        assertEquals(1, storage.getGames("Джек"));
        assertEquals(0, storage.getShownGames("Джек"));
    }

    @Test
    public void secondWelcomeShowsOne() {
        storage.addGame("Джек");
        storage.addGame("Джек");
        assertEquals(2, storage.getGames("Джек"));
        assertEquals(1, storage.getShownGames("Джек"));
    }

    @Test
    public void gamesCountByName() {
        storage.addGame("Джек");
        storage.addGame("Джек");
        storage.addGame("Билли");

        assertEquals(2, storage.getGames("Джек"));
        assertEquals(1, storage.getGames("Билли"));
        assertEquals(0, storage.getGames("Никого"));
    }

    @Test
    public void savesToJsonFile() {
        storage.addGame("Капитан");
        assertTrue(testFile.exists());
        assertEquals(1, storage.getGames("Капитан"));
    }
}
