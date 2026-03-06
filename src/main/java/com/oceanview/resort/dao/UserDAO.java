package com.oceanview.resort.dao;

import com.oceanview.resort.model.User;
import com.oceanview.resort.util.DBConnection;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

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
    
    public List<User> getAllUsers() {
        List<User> users = new ArrayList<>();

        String sql = "SELECT user_id, username, password_hash, role, status, created_by, created_at, modified_by, modified_at " +
                     "FROM users ORDER BY user_id DESC";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                users.add(mapRow(rs));
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return users;
    }

    public User findById(int userId) {
        String sql = "SELECT user_id, username, password_hash, role, status, created_by, created_at, modified_by, modified_at " +
                     "FROM users WHERE user_id = ?";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, userId);

            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    return mapRow(rs);
                }
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return null;
    }

    public User findByUsername(String username) {
        String sql = "SELECT user_id, username, password_hash, role, status, created_by, created_at, modified_by, modified_at " +
                     "FROM users WHERE username = ?";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, username);

            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    return mapRow(rs);
                }
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return null;
    }

    public boolean insertUser(String username,
                              String passwordHash,
                              String role,
                              String status,
                              int createdBy) {

        String sql = "INSERT INTO users (username, password_hash, role, status, created_by) " +
                     "VALUES (?, ?, ?, ?, ?)";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, username);
            ps.setString(2, passwordHash);
            ps.setString(3, role);
            ps.setString(4, status);
            ps.setInt(5, createdBy);

            return ps.executeUpdate() > 0;

        } catch (Exception e) {
            e.printStackTrace();
        }

        return false;
    }

    public boolean updateUser(int userId,
                              String username,
                              String role,
                              String status,
                              int modifiedBy) {

        String sql = "UPDATE users " +
                     "SET username = ?, role = ?, status = ?, modified_by = ?, modified_at = CURRENT_TIMESTAMP " +
                     "WHERE user_id = ?";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, username);
            ps.setString(2, role);
            ps.setString(3, status);
            ps.setInt(4, modifiedBy);
            ps.setInt(5, userId);

            return ps.executeUpdate() > 0;

        } catch (Exception e) {
            e.printStackTrace();
        }

        return false;
    }

    public boolean updateUserWithPassword(int userId,
                                          String username,
                                          String passwordHash,
                                          String role,
                                          String status,
                                          int modifiedBy) {

        String sql = "UPDATE users " +
                     "SET username = ?, password_hash = ?, role = ?, status = ?, modified_by = ?, modified_at = CURRENT_TIMESTAMP " +
                     "WHERE user_id = ?";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, username);
            ps.setString(2, passwordHash);
            ps.setString(3, role);
            ps.setString(4, status);
            ps.setInt(5, modifiedBy);
            ps.setInt(6, userId);

            return ps.executeUpdate() > 0;

        } catch (Exception e) {
            e.printStackTrace();
        }

        return false;
    }

    public boolean deleteUser(int userId) {
        String sql = "DELETE FROM users WHERE user_id = ?";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, userId);
            return ps.executeUpdate() > 0;

        } catch (Exception e) {
            e.printStackTrace();
        }

        return false;
    }

    public User login(String username, String passwordHash) {
        String sql = "SELECT user_id, username, password_hash, role, status, created_by, created_at, modified_by, modified_at " +
                     "FROM users WHERE username = ? AND password_hash = ? AND status = 'ACTIVE'";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, username);
            ps.setString(2, passwordHash);

            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    return mapRow(rs);
                }
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return null;
    }

    private User mapRow(ResultSet rs) throws Exception {
        User user = new User();
        user.setUserId(rs.getInt("user_id"));
        user.setUsername(rs.getString("username"));
        user.setPasswordHash(rs.getString("password_hash"));
        user.setRole(rs.getString("role"));
        user.setStatus(rs.getString("status"));
        user.setCreatedBy((Integer) rs.getObject("created_by"));
        user.setCreatedAt(rs.getTimestamp("created_at"));
        user.setModifiedBy((Integer) rs.getObject("modified_by"));
        user.setModifiedAt(rs.getTimestamp("modified_at"));
        return user;
    }
}