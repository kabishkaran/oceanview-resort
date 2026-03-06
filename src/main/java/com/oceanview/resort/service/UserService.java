package com.oceanview.resort.service;

import com.oceanview.resort.dao.UserDAO;
import com.oceanview.resort.model.User;

import java.util.List;

public class UserService {

    private final UserDAO userDAO = new UserDAO();

    public static class Result {
        public boolean success;
        public String message;
    }

    public List<User> getAllUsers() {
        return userDAO.getAllUsers();
    }

    public User getUserById(int userId) {
        if (userId <= 0) {
            return null;
        }
        return userDAO.findById(userId);
    }

    public Result createUser(String username,
                             String password,
                             String role,
                             String status,
                             int createdBy) {

        Result result = new Result();

        if (username == null || username.trim().isEmpty()) {
            result.message = "Username is required.";
            return result;
        }

        if (password == null || password.trim().isEmpty()) {
            result.message = "Password is required.";
            return result;
        }

        if (role == null || role.trim().isEmpty()) {
            result.message = "Role is required.";
            return result;
        }

        if (status == null || status.trim().isEmpty()) {
            result.message = "Status is required.";
            return result;
        }

        User existing = userDAO.findByUsername(username.trim());
        if (existing != null) {
            result.message = "Username already exists.";
            return result;
        }

        boolean saved = userDAO.insertUser(
                username.trim(),
                password.trim(),
                role.trim().toUpperCase(),
                status.trim().toUpperCase(),
                createdBy
        );

        if (!saved) {
            result.message = "Failed to save user.";
            return result;
        }

        result.success = true;
        result.message = "User saved successfully.";
        return result;
    }

    public Result updateUser(int userId,
                             String username,
                             String password,
                             String role,
                             String status,
                             int modifiedBy) {

        Result result = new Result();

        if (userId <= 0) {
            result.message = "Invalid user.";
            return result;
        }

        if (username == null || username.trim().isEmpty()) {
            result.message = "Username is required.";
            return result;
        }

        if (role == null || role.trim().isEmpty()) {
            result.message = "Role is required.";
            return result;
        }

        if (status == null || status.trim().isEmpty()) {
            result.message = "Status is required.";
            return result;
        }

        User existing = userDAO.findById(userId);
        if (existing == null) {
            result.message = "User not found.";
            return result;
        }

        User usernameExists = userDAO.findByUsername(username.trim());
        if (usernameExists != null && usernameExists.getUserId() != userId) {
            result.message = "Username already exists.";
            return result;
        }

        boolean updated;

        if (password != null && !password.trim().isEmpty()) {
            updated = userDAO.updateUserWithPassword(
                    userId,
                    username.trim(),
                    password.trim(),
                    role.trim().toUpperCase(),
                    status.trim().toUpperCase(),
                    modifiedBy
            );
        } else {
            updated = userDAO.updateUser(
                    userId,
                    username.trim(),
                    role.trim().toUpperCase(),
                    status.trim().toUpperCase(),
                    modifiedBy
            );
        }

        if (!updated) {
            result.message = "Failed to update user.";
            return result;
        }

        result.success = true;
        result.message = "User updated successfully.";
        return result;
    }

    public Result deleteUser(int userId) {
        Result result = new Result();

        if (userId <= 0) {
            result.message = "Invalid user.";
            return result;
        }

        boolean deleted = userDAO.deleteUser(userId);

        if (!deleted) {
            result.message = "Failed to delete user.";
            return result;
        }

        result.success = true;
        result.message = "User deleted successfully.";
        return result;
    }

    public User login(String username, String password) {
        if (username == null || password == null) {
            return null;
        }

        return userDAO.login(username.trim(), password.trim());
    }
}