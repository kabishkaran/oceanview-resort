package com.oceanview.resort.controller;

import com.oceanview.resort.model.BillViewModel;
import com.oceanview.resort.service.BillingService;

import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

import java.io.IOException;

public class BillingServlet extends HttpServlet {

    private final BillingService billingService = new BillingService();

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        HttpSession session = request.getSession(false);

        if (session == null || session.getAttribute("userId") == null) {
            response.sendRedirect(request.getContextPath() + "/login.jsp?error=Please+login+first");
            return;
        }

        String reservationNo = request.getParameter("reservationNo");

        if (reservationNo == null || reservationNo.trim().isEmpty()) {
            request.getRequestDispatcher("/billing/bill.jsp").forward(request, response);
            return;
        }

        BillViewModel bill = billingService.calculateBill(reservationNo);

        if (bill == null) {
            request.setAttribute("error", "Reservation not found.");
            request.getRequestDispatcher("/billing/bill.jsp").forward(request, response);
            return;
        }

        request.setAttribute("bill", bill);
        request.getRequestDispatcher("/billing/printBill.jsp").forward(request, response);
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        doGet(request, response);
    }
}