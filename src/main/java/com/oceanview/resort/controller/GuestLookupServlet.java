package com.oceanview.resort.controller;

import com.oceanview.resort.dao.GuestDAO;
import com.oceanview.resort.model.Guest;

import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;

public class GuestLookupServlet extends HttpServlet {

    private final GuestDAO guestDAO = new GuestDAO();

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        String contactNumber = request.getParameter("contactNumber");
        String email = request.getParameter("email");

        Guest guest = guestDAO.findByContactOrEmail(contactNumber, email);

        response.setContentType("application/json");
        response.setCharacterEncoding("UTF-8");

        if (guest == null) {
            response.getWriter().write("{\"found\":false}");
            return;
        }

        String json = "{"
                + "\"found\":true,"
                + "\"guestId\":" + guest.getGuestId() + ","
                + "\"fullName\":\"" + escapeJson(guest.getFullName()) + "\","
                + "\"address\":\"" + escapeJson(guest.getAddress()) + "\","
                + "\"contactNumber\":\"" + escapeJson(guest.getContactNumber()) + "\","
                + "\"email\":\"" + escapeJson(guest.getEmail()) + "\""
                + "}";

        response.getWriter().write(json);
    }

    private String escapeJson(String value) {
        if (value == null) return "";
        return value.replace("\\", "\\\\").replace("\"", "\\\"");
    }
}