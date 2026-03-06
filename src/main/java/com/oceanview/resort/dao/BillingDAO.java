package com.oceanview.resort.dao;

import com.oceanview.resort.model.BillViewModel;
import com.oceanview.resort.util.DBConnection;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

public class BillingDAO {

    public BillViewModel getBillDataByReservationNo(String reservationNo) {

        String sql =
            "SELECT r.reservation_no, r.check_in_date, r.check_out_date, " +
            "g.full_name, " +
            "rm.room_number, " +
            "rt.type_name, rt.rate_per_night " +
            "FROM reservations r " +
            "JOIN guests g ON r.guest_id = g.guest_id " +
            "JOIN rooms rm ON r.room_id = rm.room_id " +
            "JOIN room_types rt ON rm.room_type_id = rt.room_type_id " +
            "WHERE r.reservation_no = ? " +
            "LIMIT 1";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, reservationNo);

            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    BillViewModel bill = new BillViewModel();
                    bill.setReservationNo(rs.getString("reservation_no"));
                    bill.setGuestName(rs.getString("full_name"));
                    bill.setRoomNumber(rs.getString("room_number"));
                    bill.setRoomType(rs.getString("type_name"));
                    bill.setCheckInDate(rs.getDate("check_in_date").toString());
                    bill.setCheckOutDate(rs.getDate("check_out_date").toString());
                    bill.setRatePerNight(rs.getDouble("rate_per_night"));
                    return bill;
                }
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return null;
    }
}