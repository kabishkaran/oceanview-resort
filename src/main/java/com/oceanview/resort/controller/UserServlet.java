package com.oceanview.resort.controller;

import com.oceanview.resort.model.User;
import com.oceanview.resort.service.UserService;

import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

import java.io.IOException;
import java.net.URLEncoder;
import java.util.List;

public class UserServlet extends HttpServlet {

    private final UserService service = new UserService();

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        HttpSession session = request.getSession(false);

        if (session == null || session.getAttribute("userId") == null) {
            response.sendRedirect(request.getContextPath() + "/login.jsp?error=Please+login+first");
            return;
        }

        String sessionRole = String.valueOf(session.getAttribute("role"));
        if (!"ADMIN".equalsIgnoreCase(sessionRole)) {
            response.sendRedirect(request.getContextPath() + "/dashboard.jsp?error=Access+denied");
            return;
        }

        String action = request.getParameter("action");
        String msg = request.getParameter("msg");
        String error = request.getParameter("error");

        if ("list".equalsIgnoreCase(action)) {
            List<User> users = service.getAllUsers();

            request.setAttribute("users", users);
            request.setAttribute("msg", msg);
            request.setAttribute("error", error);

            request.getRequestDispatcher("/user/userList.jsp")
                    .forward(request, response);
            return;
        }

        if ("add".equalsIgnoreCase(action)) {
            request.setAttribute("msg", msg);
            request.setAttribute("error", error);
            request.getRequestDispatcher("/user/addUser.jsp").forward(request, response);
            return;
        }

        if ("edit".equalsIgnoreCase(action)) {
            int userId;
            try {
                userId = Integer.parseInt(request.getParameter("userId"));
            } catch (Exception e) {
                response.sendRedirect(request.getContextPath()
                        + "/UserServlet?action=list&error="
                        + URLEncoder.encode("Invalid user ID.", "UTF-8"));
                return;
            }

            User user = service.getUserById(userId);

            if (user == null) {
                response.sendRedirect(request.getContextPath()
                        + "/UserServlet?action=list&error="
                        + URLEncoder.encode("User not found.", "UTF-8"));
                return;
            }

            request.setAttribute("user", user);
            request.setAttribute("msg", msg);
            request.setAttribute("error", error);

            request.getRequestDispatcher("/user/editUser.jsp").forward(request, response);
            return;
        }

        if ("delete".equalsIgnoreCase(action)) {
            int userId;
            try {
                userId = Integer.parseInt(request.getParameter("userId"));
            } catch (Exception e) {
                response.sendRedirect(request.getContextPath()
                        + "/UserServlet?action=list&error="
                        + URLEncoder.encode("Invalid user ID.", "UTF-8"));
                return;
            }

            Integer sessionUserId = null;
            try {
                sessionUserId = Integer.parseInt(session.getAttribute("userId").toString());
            } catch (Exception ignored) {
            }

            if (sessionUserId != null && sessionUserId == userId) {
                response.sendRedirect(request.getContextPath()
                        + "/UserServlet?action=list&error="
                        + URLEncoder.encode("You cannot delete your own account.", "UTF-8"));
                return;
            }

            UserService.Result result = service.deleteUser(userId);

            if (result.success) {
                response.sendRedirect(request.getContextPath()
                        + "/UserServlet?action=list&msg="
                        + URLEncoder.encode(result.message, "UTF-8"));
            } else {
                response.sendRedirect(request.getContextPath()
                        + "/UserServlet?action=list&error="
                        + URLEncoder.encode(result.message, "UTF-8"));
            }
            return;
        }

        response.sendRedirect(request.getContextPath() + "/UserServlet?action=list");
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        HttpSession session = request.getSession(false);

        if (session == null || session.getAttribute("userId") == null) {
            response.sendRedirect(request.getContextPath() + "/login.jsp?error=Please+login+first");
            return;
        }

        String sessionRole = String.valueOf(session.getAttribute("role"));
        if (!"ADMIN".equalsIgnoreCase(sessionRole)) {
            response.sendRedirect(request.getContextPath() + "/dashboard.jsp?error=Access+denied");
            return;
        }

        int currentUserId;
        try {
            currentUserId = Integer.parseInt(session.getAttribute("userId").toString());
        } catch (Exception e) {
            response.sendRedirect(request.getContextPath() + "/login.jsp?error=Invalid+session");
            return;
        }

        String action = request.getParameter("action");

        if ("insert".equalsIgnoreCase(action)) {
            String username = request.getParameter("username");
            String password = request.getParameter("password");
            String role = request.getParameter("role");
            String status = request.getParameter("status");

            UserService.Result result = service.createUser(
                    username,
                    password,
                    role,
                    status,
                    currentUserId
            );

            if (result.success) {
                response.sendRedirect(request.getContextPath()
                        + "/UserServlet?action=list&msg="
                        + URLEncoder.encode(result.message, "UTF-8"));
            } else {
                response.sendRedirect(request.getContextPath()
                        + "/UserServlet?action=add&error="
                        + URLEncoder.encode(result.message, "UTF-8"));
            }
            return;
        }

        if ("update".equalsIgnoreCase(action)) {
            int userId;
            try {
                userId = Integer.parseInt(request.getParameter("userId"));
            } catch (Exception e) {
                response.sendRedirect(request.getContextPath()
                        + "/UserServlet?action=list&error="
                        + URLEncoder.encode("Invalid user ID.", "UTF-8"));
                return;
            }

            String username = request.getParameter("username");
            String password = request.getParameter("password");
            String role = request.getParameter("role");
            String status = request.getParameter("status");

            UserService.Result result = service.updateUser(
                    userId,
                    username,
                    password,
                    role,
                    status,
                    currentUserId
            );

            if (result.success) {
                response.sendRedirect(request.getContextPath()
                        + "/UserServlet?action=list&msg="
                        + URLEncoder.encode(result.message, "UTF-8"));
            } else {
                response.sendRedirect(request.getContextPath()
                        + "/UserServlet?action=edit&userId=" + userId
                        + "&error="
                        + URLEncoder.encode(result.message, "UTF-8"));
            }
            return;
        }

        response.sendRedirect(request.getContextPath() + "/UserServlet?action=list");
    }
}