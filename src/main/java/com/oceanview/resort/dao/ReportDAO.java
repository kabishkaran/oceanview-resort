package com.oceanview.resort.dao;

import com.oceanview.resort.model.ReportSummary;
import com.oceanview.resort.model.ReservationViewModel;
import com.oceanview.resort.util.DBConnection;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

public class ReportDAO {

    public ReportSummary getSummary() {
        ReportSummary summary = new ReportSummary();

        String totalReservationsSql = "SELECT COUNT(*) FROM reservations";
        String activeReservationsSql = "SELECT COUNT(*) FROM reservations WHERE UPPER(status) <> 'CANCELLED'";
        String cancelledReservationsSql = "SELECT COUNT(*) FROM reservations WHERE UPPER(status) = 'CANCELLED'";
        String totalUsersSql = "SELECT COUNT(*) FROM users";

        try (Connection conn = DBConnection.getConnection()) {

            try (PreparedStatement ps = conn.prepareStatement(totalReservationsSql);
                 ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    summary.setTotalReservations(rs.getInt(1));
                }
            }

            try (PreparedStatement ps = conn.prepareStatement(activeReservationsSql);
                 ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    summary.setActiveReservations(rs.getInt(1));
                }
            }

            try (PreparedStatement ps = conn.prepareStatement(cancelledReservationsSql);
                 ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    summary.setCancelledReservations(rs.getInt(1));
                }
            }

            try (PreparedStatement ps = conn.prepareStatement(totalUsersSql);
                 ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    summary.setTotalUsers(rs.getInt(1));
                }
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return summary;
    }

    public List<ReservationViewModel> getRecentReservations() {
        List<ReservationViewModel> list = new ArrayList<>();

        String sql =
                "SELECT r.reservation_no, g.full_name, rm.room_number, rm.room_type, " +
                "r.check_in_date, r.check_out_date, r.status " +
                "FROM reservations r " +
                "INNER JOIN guests g ON r.guest_id = g.guest_id " +
                "INNER JOIN rooms rm ON r.room_id = rm.room_id " +
                "ORDER BY r.check_in_date DESC " +
                "LIMIT 10";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                ReservationViewModel r = new ReservationViewModel();
                r.setReservationNo(rs.getString("reservation_no"));
                r.setGuestName(rs.getString("full_name"));
                r.setRoomNumber(rs.getString("room_number"));
                r.setRoomType(rs.getString("room_type"));
                r.setCheckInDate(rs.getDate("check_in_date").toString());
                r.setCheckOutDate(rs.getDate("check_out_date").toString());
                r.setStatus(rs.getString("status"));
                list.add(r);
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return list;
    }

    public List<ReservationViewModel> getReservationsByDateRange(String fromDate, String toDate) {
        List<ReservationViewModel> list = new ArrayList<>();

        String sql =
                "SELECT r.reservation_no, g.full_name, rm.room_number, rm.room_type, " +
                "r.check_in_date, r.check_out_date, r.status " +
                "FROM reservations r " +
                "INNER JOIN guests g ON r.guest_id = g.guest_id " +
                "INNER JOIN rooms rm ON r.room_id = rm.room_id " +
                "WHERE r.check_in_date BETWEEN ? AND ? " +
                "ORDER BY r.check_in_date DESC";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, fromDate);
            ps.setString(2, toDate);

            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    ReservationViewModel r = new ReservationViewModel();
                    r.setReservationNo(rs.getString("reservation_no"));
                    r.setGuestName(rs.getString("full_name"));
                    r.setRoomNumber(rs.getString("room_number"));
                    r.setRoomType(rs.getString("room_type"));
                    r.setCheckInDate(rs.getDate("check_in_date").toString());
                    r.setCheckOutDate(rs.getDate("check_out_date").toString());
                    r.setStatus(rs.getString("status"));
                    list.add(r);
                }
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return list;
    }
}