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

@WebServlet("/restart")
public class RestartServlet extends HttpServlet {

    private final SessionHelper sessionHelper = new SessionHelper();

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        PlayerInfo player = sessionHelper.getPlayer(request.getSession());
        GameEngine engine = GameFactory.getEngine();
        StorageFactory.getStorage().addGame(player.getName());
        sessionHelper.restartGame(player, engine.getStartStepId());
        response.sendRedirect(request.getContextPath() + "/game");
    }

}
