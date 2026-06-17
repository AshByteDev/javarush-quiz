package com.javarush.quiz.servlet;

import com.javarush.quiz.model.PlayerInfo;
import com.javarush.quiz.service.GameEngine;
import com.javarush.quiz.service.SessionHelper;
import com.javarush.quiz.web.GameFactory;
import com.javarush.quiz.web.StorageFactory;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;

@WebServlet("/start")
public class StartGameServlet extends HttpServlet {

    private final SessionHelper sessionHelper = new SessionHelper();

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        request.setCharacterEncoding("UTF-8");

        String name = request.getParameter("name");
        if (name == null || name.trim().isEmpty()) {
            name = "Капитан";
        }

        GameEngine engine = GameFactory.getEngine();
        PlayerInfo player = sessionHelper.getPlayer(request.getSession());
        player.setName(name.trim());
        StorageFactory.getStorage().addGame(player.getName());
        sessionHelper.startNewGame(player, engine.getStartStepId());

        response.sendRedirect(request.getContextPath() + "/game");
    }
}
