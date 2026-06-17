package com.javarush.quiz.web;

import com.javarush.quiz.quest.PirateQuest;
import com.javarush.quiz.quest.Quest;
import com.javarush.quiz.service.GameEngine;

public class GameFactory {

    private static final Quest quest = new PirateQuest();
    private static final GameEngine engine = new GameEngine(quest);

    public static GameEngine getEngine() {
        return engine;
    }
}
