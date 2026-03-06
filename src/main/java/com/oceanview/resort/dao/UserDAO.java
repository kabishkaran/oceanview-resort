package com.oceanview.resort.dao;

import com.oceanview.resort.util.DBConnection;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

public class UserDAO {

    public static class LoginResult {
        public int userId;
        public String username;
        public String role;
        public String status;
    }

    public LoginResult validateUser(String username, String password) {

        String sql = "SELECT user_id, username, role, status "
                   + "FROM users "
                   + "WHERE username = ? AND password_hash = ? "
                   + "LIMIT 1";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, username);
            ps.setString(2, password);

            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    LoginResult r = new LoginResult();
                    r.userId = rs.getInt("user_id");
                    r.username = rs.getString("username");
                    r.role = rs.getString("role");
                    r.status = rs.getString("status");
                    return r;
                }
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return null;
    }
}   