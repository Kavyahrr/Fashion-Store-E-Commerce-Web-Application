package com.fashionstore.dao;

import java.sql.SQLException;

import com.fashionstore.model.User;

public interface UserDAO {

    boolean registerUser(User user) throws SQLException;

    User loginUser(String email, String password) throws SQLException;

    User getUserById(int userId) throws SQLException;

    User getUserByEmail(String email) throws SQLException;

    boolean isEmailExists(String email) throws SQLException;

    boolean updateUser(User user) throws SQLException;

    boolean changePassword(int userId, String newPassword) throws SQLException;
}
