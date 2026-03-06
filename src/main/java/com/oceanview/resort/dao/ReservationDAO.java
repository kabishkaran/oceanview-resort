package com.oceanview.resort.dao;

import com.oceanview.resort.model.ReservationViewModel;
import com.oceanview.resort.util.DBConnection;

import java.sql.*;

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
            ps.setDate(2, checkIn);   // newCheckIn < existingCheckOut
            ps.setDate(3, checkOut);  // newCheckOut > existingCheckIn

            try (ResultSet rs = ps.executeQuery()) {
                rs.next();
                return rs.getInt("cnt") == 0;
            }
        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }

    public String generateReservationNo() {

    String prefix = "RES-" + java.time.Year.now().getValue() + "-";
    String sql = "SELECT reservation_no FROM reservations ORDER BY reservation_no DESC LIMIT 1";

    try (Connection con = DBConnection.getConnection();
         PreparedStatement ps = con.prepareStatement(sql);
         ResultSet rs = ps.executeQuery()) {

        if (rs.next()) {

            String lastNo = rs.getString("reservation_no");
            String numberPart = lastNo.substring(lastNo.lastIndexOf("-") + 1);

            int next = Integer.parseInt(numberPart) + 1;

            return prefix + String.format("%04d", next);
        }

    } catch (Exception e) {
        e.printStackTrace();
    }

    return prefix + "0001";
}
    
    public int insertGuest(String fullName, String address, String contact, String email, int createdBy) {
        String sql =
            "INSERT INTO guests (full_name, address, contact_number, email, created_by) " +
            "VALUES (?, ?, ?, ?, ?)";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {

            ps.setString(1, fullName);
            ps.setString(2, address);
            ps.setString(3, contact);
            ps.setString(4, email);
            ps.setInt(5, createdBy);

            ps.executeUpdate();

            try (ResultSet keys = ps.getGeneratedKeys()) {
                if (keys.next()) return keys.getInt(1);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return -1;
    }

    public boolean insertReservation(String reservationNo, int guestId, int roomId,
                                 java.sql.Date checkIn, java.sql.Date checkOut, int createdBy) {

    String sql = "INSERT INTO reservations " +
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

        return ps.executeUpdate() == 1;

    } catch (Exception e) {
        e.printStackTrace();
    }

    return false;
}

    public ReservationViewModel findByReservationNo(String reservationNo) {
        String sql =
            "SELECT r.reservation_no, r.check_in_date, r.check_out_date, r.status, " +
            "g.full_name, g.contact_number, g.email, " +
            "rm.room_number, rt.type_name " +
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
                if (!rs.next()) return null;

                ReservationViewModel m = new ReservationViewModel();
                m.reservationNo = rs.getString("reservation_no");
                m.guestName = rs.getString("full_name");
                m.contactNumber = rs.getString("contact_number");
                m.email = rs.getString("email");
                m.roomNumber = rs.getString("room_number");
                m.roomType = rs.getString("type_name");
                m.checkInDate = rs.getDate("check_in_date").toString();
                m.checkOutDate = rs.getDate("check_out_date").toString();
                m.status = rs.getString("status");
                return m;
            }
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }
}