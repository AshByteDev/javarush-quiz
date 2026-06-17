package com.javarush.quiz.web;

import com.javarush.quiz.service.PlayerStatsStorage;

public class StorageFactory {

    private static final PlayerStatsStorage storage = new PlayerStatsStorage();

    public static PlayerStatsStorage getStorage() {
        return storage;
    }
}
