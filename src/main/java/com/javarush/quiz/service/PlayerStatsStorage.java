package com.javarush.quiz.service;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.javarush.quiz.model.PlayerStats;

import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.io.Reader;
import java.io.Writer;

public class PlayerStatsStorage {

    private final File file;
    private final Gson gson;

    public PlayerStatsStorage() {
        this(getDefaultFile());
    }

    public PlayerStatsStorage(File file) {
        this.file = file;
        this.gson = new GsonBuilder().setPrettyPrinting().create();
    }

    private static File getDefaultFile() {
        File dir = getDataDir();
        if (!dir.exists()) {
            dir.mkdirs();
        }
        return new File(dir, "players.json");
    }

    private static File getDataDir() {
        String customDir = System.getProperty("quiz.data.dir");
        if (customDir != null && !customDir.trim().isEmpty()) {
            return new File(customDir.trim());
        }

        File current = new File(System.getProperty("user.dir"));
        while (current != null) {
            if (new File(current, "pom.xml").exists()) {
                return new File(current, "data");
            }
            current = current.getParentFile();
        }

        return new File("data");
    }

    public synchronized void addGame(String name) {
        if (name == null || name.trim().isEmpty()) {
            return;
        }
        String playerName = name.trim();
        PlayerStats stats = load();
        stats.addGame(playerName);
        save(stats);
    }

    public synchronized int getGames(String name) {
        if (name == null || name.trim().isEmpty()) {
            return 0;
        }
        return load().getGamesForName(name.trim());
    }

    public synchronized int getShownGames(String name) {
        int games = getGames(name);
        if (games <= 0) {
            return 0;
        }
        return games - 1;
    }

    public File getFile() {
        return file;
    }

    private PlayerStats load() {
        if (!file.exists()) {
            return new PlayerStats();
        }
        Reader reader = null;
        try {
            reader = new FileReader(file);
            PlayerStats stats = gson.fromJson(reader, PlayerStats.class);
            if (stats == null || stats.getPlayers() == null) {
                return new PlayerStats();
            }
            return stats;
        } catch (IOException e) {
            return new PlayerStats();
        } finally {
            closeQuietly(reader);
        }
    }

    private void save(PlayerStats stats) {
        Writer writer = null;
        try {
            writer = new FileWriter(file);
            gson.toJson(stats, writer);
        } catch (IOException e) {
            throw new IllegalStateException("Не удалось сохранить статистику в " + file.getPath(), e);
        } finally {
            closeQuietly(writer);
        }
    }

    private void closeQuietly(AutoCloseable closeable) {
        if (closeable != null) {
            try {
                closeable.close();
            } catch (Exception e) {
                // ignore
            }
        }
    }
}
