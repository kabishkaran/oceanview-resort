package com.oceanview.resort.controller;

import com.oceanview.resort.dao.ReservationDAO;
import com.oceanview.resort.dao.RoomDAO;
import com.oceanview.resort.model.ReservationViewModel;
import com.oceanview.resort.model.Room;
import com.oceanview.resort.service.ReservationService;

import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

import java.io.IOException;
import java.net.URLEncoder;
import java.util.List;

public class ReservationServlet extends HttpServlet {

    private final ReservationService service = new ReservationService();
    private final ReservationDAO reservationDAO = new ReservationDAO();
    private final RoomDAO roomDAO = new RoomDAO();

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        HttpSession session = request.getSession(false);

        if (session == null || session.getAttribute("userId") == null) {
            response.sendRedirect(request.getContextPath() + "/login.jsp?error=Please+login+first");
            return;
        }

        String reservationNoParam = request.getParameter("reservationNo");
        String msg = request.getParameter("msg");
        String error = request.getParameter("error");

        if (reservationNoParam != null && !reservationNoParam.trim().isEmpty()) {
            ReservationViewModel reservation = service.getReservation(reservationNoParam);

            if (reservation == null) {
                request.setAttribute("error", "Reservation not found.");
            } else {
                request.setAttribute("reservation", reservation);
            }

            request.getRequestDispatcher("/reservation/reservationDetails.jsp")
                   .forward(request, response);
            return;
        }

        String generatedReservationNo = reservationDAO.generateReservationNo();
        List<Room> rooms = roomDAO.getAvailableRooms();

        request.setAttribute("reservationNo", generatedReservationNo);
        request.setAttribute("rooms", rooms);
        request.setAttribute("msg", msg);
        request.setAttribute("error", error);

        request.getRequestDispatcher("/reservation/addReservation.jsp")
               .forward(request, response);
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        HttpSession session = request.getSession(false);

        if (session == null || session.getAttribute("userId") == null) {
            response.sendRedirect(request.getContextPath() + "/login.jsp?error=Please+login+first");
            return;
        }

        int userId;
        try {
            userId = Integer.parseInt(session.getAttribute("userId").toString());
        } catch (Exception e) {
            response.sendRedirect(request.getContextPath() + "/login.jsp?error=Invalid+session");
            return;
        }

        String reservationNo = request.getParameter("reservationNo");
        String fullName = request.getParameter("fullName");
        String address = request.getParameter("address");
        String contactNumber = request.getParameter("contactNumber");
        String email = request.getParameter("email");
        String roomIdStr = request.getParameter("roomId");
        String checkInDate = request.getParameter("checkInDate");
        String checkOutDate = request.getParameter("checkOutDate");

        int roomId = -1;
        try {
            roomId = Integer.parseInt(roomIdStr);
        } catch (Exception e) {
            roomId = -1;
        }

        ReservationService.Result result = service.createReservation(
                reservationNo,
                fullName,
                address,
                contactNumber,
                email,
                roomId,
                checkInDate,
                checkOutDate,
                userId
        );

        if (result.success) {
            response.sendRedirect(
                    request.getContextPath() + "/ReservationServlet?msg=" +
                    URLEncoder.encode(result.message, "UTF-8")
            );
        } else {
            response.sendRedirect(
                    request.getContextPath() + "/ReservationServlet?error=" +
                    URLEncoder.encode(result.message, "UTF-8")
            );
        }
    }
}