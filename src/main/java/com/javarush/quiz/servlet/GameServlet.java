package com.javarush.quiz.servlet;

import com.javarush.quiz.model.GameResult;
import com.javarush.quiz.model.PlayerInfo;
import com.javarush.quiz.model.Question;
import com.javarush.quiz.service.GameEngine;
import com.javarush.quiz.service.SessionHelper;
import com.javarush.quiz.service.StepResult;
import com.javarush.quiz.web.GameFactory;
import com.javarush.quiz.web.RequestHelper;
import com.javarush.quiz.web.StorageFactory;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;

@WebServlet("/game")
public class GameServlet extends HttpServlet {

    private final SessionHelper sessionHelper = new SessionHelper();

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        PlayerInfo player = sessionHelper.getPlayer(request.getSession());

        if (player.getCurrentStepId() == null) {
            if (sessionHelper.getPlayer(request.getSession()).getLastResult() != GameResult.IN_PROGRESS) {
                response.sendRedirect(request.getContextPath() + "/result");
                return;
            }
            response.sendRedirect(request.getContextPath() + "/welcome");
            return;
        }

        showQuestion(request, response, player);
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        request.setCharacterEncoding("UTF-8");

        PlayerInfo player = sessionHelper.getPlayer(request.getSession());
        String stepId = player.getCurrentStepId();

        if (stepId == null) {
            response.sendRedirect(request.getContextPath() + "/welcome");
            return;
        }

        String answerParam = request.getParameter("answer");
        int answerIndex = 0;
        if (answerParam != null) {
            try {
                answerIndex = Integer.parseInt(answerParam);
            } catch (NumberFormatException e) {
                answerIndex = 0;
            }
        }

        GameEngine engine = GameFactory.getEngine();
        StepResult stepResult = engine.makeMove(stepId, answerIndex);
        sessionHelper.saveMoveResult(player, stepResult);

        if (stepResult.isGameOver()) {
            response.sendRedirect(request.getContextPath() + "/result");
        } else {
            showQuestion(request, response, player);
        }
    }

    private void showQuestion(HttpServletRequest request, HttpServletResponse response, PlayerInfo player)
            throws ServletException, IOException {
        GameEngine engine = GameFactory.getEngine();
        Question question = engine.getQuestion(player.getCurrentStepId());
        request.setAttribute("player", player);
        request.setAttribute("question", question);
        request.setAttribute("gamesCount", StorageFactory.getStorage().getShownGames(player.getName()));
        RequestHelper.putUserIp(request);
        request.getRequestDispatcher("/game.jsp").forward(request, response);
    }
}
