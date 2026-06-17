package com.javarush.quiz.web;

import javax.servlet.http.HttpServletRequest;

public class RequestHelper {

    public static void putUserIp(HttpServletRequest request) {
        request.setAttribute("userIp", request.getRemoteAddr());
    }
}
