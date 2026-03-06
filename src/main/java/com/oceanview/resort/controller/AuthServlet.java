package com.oceanview.resort.controller;

import com.oceanview.resort.dao.UserDAO;
import com.oceanview.resort.dao.UserDAO.LoginResult;

import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

import java.io.IOException;

public class AuthServlet extends HttpServlet {

    private final UserDAO userDAO = new UserDAO();

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        String username = request.getParameter("username");
        String password = request.getParameter("password");

        // Basic validation
        if (username == null || username.trim().isEmpty() ||
            password == null || password.trim().isEmpty()) {

            response.sendRedirect(request.getContextPath() + "/login.jsp?error=Please+enter+username+and+password");
            return;
        }

        LoginResult user = userDAO.validateUser(username.trim(), password);

        if (user == null) {
            response.sendRedirect(request.getContextPath() + "/login.jsp?error=Invalid+username+or+password");
            return;
        }

        if (user.status != null && !"ACTIVE".equalsIgnoreCase(user.status)) {
            response.sendRedirect(request.getContextPath() + "/login.jsp?error=Your+account+is+inactive");
            return;
        }

        // Create session
        HttpSession session = request.getSession(true);
        session.setAttribute("userId", user.userId);
        session.setAttribute("username", user.username);
        session.setAttribute("role", user.role);

        response.sendRedirect(request.getContextPath() + "/dashboard.jsp");
    }
}