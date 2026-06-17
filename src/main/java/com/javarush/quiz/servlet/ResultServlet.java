package com.javarush.quiz.servlet;

import com.javarush.quiz.model.GameResult;
import com.javarush.quiz.model.PlayerInfo;
import com.javarush.quiz.service.SessionHelper;
import com.javarush.quiz.web.RequestHelper;
import com.javarush.quiz.web.StorageFactory;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;

@WebServlet("/result")
public class ResultServlet extends HttpServlet {

    private final SessionHelper sessionHelper = new SessionHelper();

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        PlayerInfo player = sessionHelper.getPlayer(request.getSession());

        if (player.getLastResult() == GameResult.IN_PROGRESS) {
            response.sendRedirect(request.getContextPath() + "/game");
            return;
        }

        request.setAttribute("player", player);
        request.setAttribute("gamesCount", StorageFactory.getStorage().getShownGames(player.getName()));
        RequestHelper.putUserIp(request);
        request.getRequestDispatcher("/result.jsp").forward(request, response);
    }
}
