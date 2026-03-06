package com.oceanview.resort.service;

import com.oceanview.resort.dao.BillingDAO;
import com.oceanview.resort.model.BillViewModel;

import java.time.LocalDate;
import java.time.temporal.ChronoUnit;

public class BillingService {

    private final BillingDAO billingDAO = new BillingDAO();

    public BillViewModel calculateBill(String reservationNo) {

        if (reservationNo == null || reservationNo.trim().isEmpty()) {
            return null;
        }

        BillViewModel bill = billingDAO.getBillDataByReservationNo(reservationNo.trim());

        if (bill == null) {
            return null;
        }

        LocalDate checkIn = LocalDate.parse(bill.getCheckInDate());
        LocalDate checkOut = LocalDate.parse(bill.getCheckOutDate());

        long nights = ChronoUnit.DAYS.between(checkIn, checkOut);
        if (nights < 1) {
            nights = 1;
        }

        bill.setTotalNights((int) nights);
        bill.setTotalAmount(bill.getRatePerNight() * nights);

        return bill;
    }
}