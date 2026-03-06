package com.oceanview.resort.service;

import com.oceanview.resort.dao.GuestDAO;
import com.oceanview.resort.dao.ReservationDAO;
import com.oceanview.resort.model.Guest;
import com.oceanview.resort.model.ReservationViewModel;

import java.sql.Date;

public class ReservationService {

    private final ReservationDAO reservationDAO = new ReservationDAO();
    private final GuestDAO guestDAO = new GuestDAO();

    public static class Result {
        public boolean success;
        public String message;
        public ReservationViewModel reservation;
    }

    public Result createReservation(String reservationNo, String fullName, String address,
                                    String contactNumber, String email, int roomId,
                                    String checkInStr, String checkOutStr, int userId) {

        Result result = new Result();

        if (reservationNo == null || reservationNo.trim().isEmpty()) {
            result.message = "Reservation number is required.";
            return result;
        }

        if (fullName == null || fullName.trim().isEmpty()) {
            result.message = "Guest name is required.";
            return result;
        }

        if (contactNumber == null || !contactNumber.trim().matches("[0-9+]{7,20}")) {
            result.message = "Invalid contact number.";
            return result;
        }

        if (email == null || !email.trim().matches("^[A-Za-z0-9+_.-]+@(.+)$")) {
            result.message = "Invalid email address.";
            return result;
        }

        if (roomId <= 0) {
            result.message = "Please select a room.";
            return result;
        }

        Date checkInDate;
        Date checkOutDate;

        try {
            checkInDate = Date.valueOf(checkInStr);
            checkOutDate = Date.valueOf(checkOutStr);
        } catch (Exception e) {
            result.message = "Invalid date format.";
            return result;
        }

        if (!checkOutDate.after(checkInDate)) {
            result.message = "Check-out date must be after check-in date.";
            return result;
        }

        boolean available = reservationDAO.isRoomAvailable(roomId, checkInDate, checkOutDate);
        if (!available) {
            result.message = "Selected room is already booked for the given dates.";
            return result;
        }

        int guestId;

        Guest existingGuest = guestDAO.findByContactOrEmail(contactNumber, email);
        if (existingGuest != null) {
            guestId = existingGuest.getGuestId();
        } else {
            guestId = guestDAO.insertGuest(
                    fullName.trim(),
                    address == null ? "" : address.trim(),
                    contactNumber.trim(),
                    email.trim(),
                    userId
            );

            if (guestId <= 0) {
                result.message = "Failed to save guest.";
                return result;
            }
        }

        boolean saved = reservationDAO.insertReservation(
                reservationNo.trim(),
                guestId,
                roomId,
                checkInDate,
                checkOutDate,
                userId
        );

        if (!saved) {
            result.message = "Failed to save reservation.";
            return result;
        }

        result.success = true;
        result.message = "Reservation saved successfully.";
        return result;
    }

    public ReservationViewModel getReservation(String reservationNo) {
        if (reservationNo == null || reservationNo.trim().isEmpty()) {
            return null;
        }
        return reservationDAO.findByReservationNo(reservationNo.trim());
    }
}