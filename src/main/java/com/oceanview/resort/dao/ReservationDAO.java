package com.oceanview.resort.dao;

import com.oceanview.resort.model.ReservationViewModel;
import com.oceanview.resort.util.DBConnection;

import java.sql.Connection;
import java.sql.Date;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

public class ReservationDAO {

    public boolean isRoomAvailable(int roomId, Date checkIn, Date checkOut) {

        String sql =
            "SELECT COUNT(*) AS cnt " +
            "FROM reservations " +
            "WHERE room_id = ? " +
            "AND status <> 'CANCELLED' " +
            "AND (? < check_out_date AND ? > check_in_date)";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, roomId);
            ps.setDate(2, checkIn);
            ps.setDate(3, checkOut);

            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    return rs.getInt("cnt") == 0;
                }
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return false;
    }

    public boolean insertReservation(String reservationNo,
                                     int guestId,
                                     int roomId,
                                     Date checkIn,
                                     Date checkOut,
                                     int createdBy) {

        String sql =
            "INSERT INTO reservations " +
            "(reservation_no, guest_id, room_id, check_in_date, check_out_date, status, created_by) " +
            "VALUES (?, ?, ?, ?, ?, 'BOOKED', ?)";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, reservationNo);
            ps.setInt(2, guestId);
            ps.setInt(3, roomId);
            ps.setDate(4, checkIn);
            ps.setDate(5, checkOut);
            ps.setInt(6, createdBy);

            return ps.executeUpdate() > 0;

        } catch (Exception e) {
            e.printStackTrace();
        }

        return false;
    }

    public String generateReservationNo() {

        String year = String.valueOf(java.time.LocalDate.now().getYear());

        String sql =
            "SELECT reservation_no " +
            "FROM reservations " +
            "WHERE reservation_no LIKE ? " +
            "ORDER BY reservation_no DESC " +
            "LIMIT 1";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, "RES-" + year + "-%");

            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    String lastReservationNo = rs.getString("reservation_no");
                    String[] parts = lastReservationNo.split("-");
                    int number = Integer.parseInt(parts[2]);
                    number++;
                    return String.format("RES-%s-%04d", year, number);
                }
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return "RES-" + year + "-0001";
    }
    
    public ReservationViewModel findByReservationNo(String reservationNo) {

        String sql =
            "SELECT r.reservation_no, r.check_in_date, r.check_out_date, r.status, " +
            "g.full_name, g.contact_number, g.email, " +
            "rm.room_number, rm.room_id, rt.type_name " +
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
                    ReservationViewModel model = new ReservationViewModel();
                    model.setReservationNo(rs.getString("reservation_no"));
                    model.setGuestName(rs.getString("full_name"));
                    model.setContactNumber(rs.getString("contact_number"));
                    model.setEmail(rs.getString("email"));
                    model.setRoomNumber(rs.getString("room_number"));
                    model.setRoomId(rs.getInt("room_id"));
                    model.setRoomType(rs.getString("type_name"));
                    model.setCheckInDate(rs.getDate("check_in_date").toString());
                    model.setCheckOutDate(rs.getDate("check_out_date").toString());
                    model.setStatus(rs.getString("status"));
                    return model;
                }
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return null;
    }

    public List<ReservationViewModel> getAllReservations() {
        List<ReservationViewModel> list = new ArrayList<>();

        String sql =
            "SELECT r.reservation_no, r.check_in_date, r.check_out_date, r.status, " +
            "g.full_name, g.contact_number, g.email, " +
            "rm.room_number, rm.room_id, rt.type_name " +
            "FROM reservations r " +
            "JOIN guests g ON r.guest_id = g.guest_id " +
            "JOIN rooms rm ON r.room_id = rm.room_id " +
            "JOIN room_types rt ON rm.room_type_id = rt.room_type_id " +
            "ORDER BY r.created_at DESC";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                ReservationViewModel model = new ReservationViewModel();
                model.setReservationNo(rs.getString("reservation_no"));
                model.setGuestName(rs.getString("full_name"));
                model.setContactNumber(rs.getString("contact_number"));
                model.setEmail(rs.getString("email"));
                model.setRoomNumber(rs.getString("room_number"));
                model.setRoomId(rs.getInt("room_id"));
                model.setRoomType(rs.getString("type_name"));
                model.setCheckInDate(rs.getDate("check_in_date").toString());
                model.setCheckOutDate(rs.getDate("check_out_date").toString());
                model.setStatus(rs.getString("status"));
                list.add(model);
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return list;
    }

    public boolean updateReservation(String reservationNo,
                                     int roomId,
                                     Date checkIn,
                                     Date checkOut) {

        String sql =
            "UPDATE reservations " +
            "SET room_id = ?, check_in_date = ?, check_out_date = ?, modified_at = NOW() " +
            "WHERE reservation_no = ?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, roomId);
            ps.setDate(2, checkIn);
            ps.setDate(3, checkOut);
            ps.setString(4, reservationNo);

            return ps.executeUpdate() > 0;

        } catch (Exception e) {
            e.printStackTrace();
        }

        return false;
    }

    public boolean deleteReservation(String reservationNo) {

        String sql = "DELETE FROM reservations WHERE reservation_no = ?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, reservationNo);
            return ps.executeUpdate() > 0;

        } catch (Exception e) {
            e.printStackTrace();
        }

        return false;
    }
    
    public boolean cancelReservation(String reservationNo) {

        String sql =
            "UPDATE reservations " +
            "SET status = 'CANCELLED', modified_at = NOW() " +
            "WHERE reservation_no = ?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, reservationNo);
            return ps.executeUpdate() > 0;

        } catch (Exception e) {
            e.printStackTrace();
        }

        return false;
    }
}