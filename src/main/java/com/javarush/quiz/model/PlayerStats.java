package com.javarush.quiz.model;

import java.util.HashMap;
import java.util.Map;

public class PlayerStats {

    private Map<String, Integer> players;

    public PlayerStats() {
        this.players = new HashMap<String, Integer>();
    }

    public Map<String, Integer> getPlayers() {
        return players;
    }

    public void setPlayers(Map<String, Integer> players) {
        this.players = players;
    }

    public int getGamesForName(String name) {
        Integer count = players.get(name);
        if (count == null) {
            return 0;
        }
        return count;
    }

    public void addGame(String name) {
        int count = getGamesForName(name);
        players.put(name, count + 1);
    }
}
