package com.oceanview.resort.service;

import com.oceanview.resort.dao.UserDAO;
import com.oceanview.resort.model.ReportSummary;
import com.oceanview.resort.model.ReservationViewModel;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class ReportService {

    private final ReservationService reservationService = new ReservationService();
    private final UserDAO userDAO = new UserDAO();

    public ReportSummary getSummary() {
        ReportSummary summary = new ReportSummary();

        List<ReservationViewModel> reservations = reservationService.getAllReservations();
        summary.setTotalReservations(reservations.size());

        int cancelled = 0;
        int active = 0;

        for (ReservationViewModel r : reservations) {
            if (r.getStatus() != null && r.getStatus().equalsIgnoreCase("CANCELLED")) {
                cancelled++;
            } else {
                active++;
            }
        }

        summary.setCancelledReservations(cancelled);
        summary.setActiveReservations(active);
        summary.setTotalUsers(userDAO.getAllUsers().size());

        return summary;
    }

    public List<ReservationViewModel> getReservationsByDateRange(String fromDate, String toDate) {
        List<ReservationViewModel> allReservations = reservationService.getAllReservations();

        if ((fromDate == null || fromDate.trim().isEmpty()) &&
            (toDate == null || toDate.trim().isEmpty())) {
            return allReservations;
        }

        List<ReservationViewModel> filtered = new ArrayList<>();

        LocalDate from = null;
        LocalDate to = null;

        try {
            if (fromDate != null && !fromDate.trim().isEmpty()) {
                from = LocalDate.parse(fromDate);
            }
            if (toDate != null && !toDate.trim().isEmpty()) {
                to = LocalDate.parse(toDate);
            }
        } catch (Exception e) {
            return allReservations;
        }

        for (ReservationViewModel r : allReservations) {
            try {
                if (r.getCheckInDate() == null || r.getCheckInDate().trim().isEmpty()) {
                    continue;
                }

                LocalDate checkIn = LocalDate.parse(r.getCheckInDate());

                boolean matchesFrom = (from == null || !checkIn.isBefore(from));
                boolean matchesTo = (to == null || !checkIn.isAfter(to));

                if (matchesFrom && matchesTo) {
                    filtered.add(r);
                }
            } catch (Exception ignored) {
            }
        }

        return filtered;
    }
}