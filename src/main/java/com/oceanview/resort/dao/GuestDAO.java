package com.oceanview.resort.dao;

import com.oceanview.resort.model.Guest;
import com.oceanview.resort.util.DBConnection;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.Statement;

public class GuestDAO {

    public Guest findByContactOrEmail(String contactNumber, String email) {
        String sql = "SELECT guest_id, full_name, address, contact_number, email " +
                     "FROM guests " +
                     "WHERE contact_number = ? OR email = ? " +
                     "LIMIT 1";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, contactNumber == null ? "" : contactNumber.trim());
            ps.setString(2, email == null ? "" : email.trim());

            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    Guest guest = new Guest();
                    guest.setGuestId(rs.getInt("guest_id"));
                    guest.setFullName(rs.getString("full_name"));
                    guest.setAddress(rs.getString("address"));
                    guest.setContactNumber(rs.getString("contact_number"));
                    guest.setEmail(rs.getString("email"));
                    return guest;
                }
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return null;
    }

    public int insertGuest(String fullName, String address, String contactNumber, String email, int createdBy) {
        String sql = "INSERT INTO guests (full_name, address, contact_number, email, created_by) " +
                     "VALUES (?, ?, ?, ?, ?)";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {

            ps.setString(1, fullName);
            ps.setString(2, address);
            ps.setString(3, contactNumber);
            ps.setString(4, email);
            ps.setInt(5, createdBy);

            ps.executeUpdate();

            try (ResultSet rs = ps.getGeneratedKeys()) {
                if (rs.next()) {
                    return rs.getInt(1);
                }
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return -1;
    }
}