package com.oceanview.resort.controller;

import com.oceanview.resort.model.ReportSummary;
import com.oceanview.resort.model.ReservationViewModel;
import com.oceanview.resort.service.ReportService;

import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

import java.io.IOException;
import java.util.List;

public class ReportServlet extends HttpServlet {

    private final ReportService service = new ReportService();

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        HttpSession session = request.getSession(false);

        if (session == null || session.getAttribute("userId") == null) {
            response.sendRedirect(request.getContextPath() + "/login.jsp?error=Please+login+first");
            return;
        }

        String fromDate = request.getParameter("fromDate");
        String toDate = request.getParameter("toDate");

        ReportSummary summary = service.getSummary();
        List<ReservationViewModel> reservations = service.getReservationsByDateRange(fromDate, toDate);

        request.setAttribute("summary", summary);
        request.setAttribute("reservations", reservations);
        request.setAttribute("fromDate", fromDate);
        request.setAttribute("toDate", toDate);

        request.getRequestDispatcher("/reports/reports.jsp").forward(request, response);
    }
}