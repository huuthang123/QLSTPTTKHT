package com.supermarket.dao;

import com.supermarket.model.User;
import com.supermarket.util.DBConnection;

import java.sql.*;

public class UserDAO {

    // ======================================
    // ĐĂNG NHẬP (Chỉ dùng username + password)
    // ======================================
    public User login(String username, String password) {
        String staffSql = "SELECT id, fullName, username, email, role FROM tblStaff WHERE username=? AND password=?";
        String custSql  = "SELECT id, fullName, username, email FROM tblCustomer WHERE username=? AND password=?";

        Connection c = null;
        PreparedStatement ps = null;
        ResultSet rs = null;

        try {
            c = DBConnection.getConnection(); // luôn mở, không bao giờ đóng

            // 1️⃣ Kiểm tra staff
            ps = c.prepareStatement(staffSql);
            ps.setString(1, username);
            ps.setString(2, password);
            rs = ps.executeQuery();
            if (rs.next()) {
                return new User(
                    rs.getInt("id"),
                    rs.getString("fullName"),
                    rs.getString("username"),
                    rs.getString("email"),
                    password,
                    rs.getString("role")
                );
            }

            // 2️⃣ Đóng ps/rs cũ rồi kiểm tra customer
            rs.close();
            ps.close();

            ps = c.prepareStatement(custSql);
            ps.setString(1, username);
            ps.setString(2, password);
            rs = ps.executeQuery();
            if (rs.next()) {
                return new User(
                    rs.getInt("id"),
                    rs.getString("fullName"),
                    rs.getString("username"),
                    rs.getString("email"),
                    password,
                    "Customer"
                );
            }

        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            // ❌ KHÔNG ĐÓNG connection
            try { if (rs != null) rs.close(); } catch (Exception ignored) {}
            try { if (ps != null) ps.close(); } catch (Exception ignored) {}
        }
        return null;
    }

    // ======================================
    // ĐĂNG KÝ KHÁCH HÀNG
    // ======================================
    public boolean registerCustomer(String fullName, String username, String email, String password) {
        String sql = "INSERT INTO tblCustomer(fullName, username, email, password, isMember) VALUES (?,?,?,?,true)";
        Connection c = null;
        PreparedStatement ps = null;

        try {
            c = DBConnection.getConnection(); // dùng connection chung
            ps = c.prepareStatement(sql);
            ps.setString(1, fullName);
            ps.setString(2, username);
            ps.setString(3, email);
            ps.setString(4, password);
            return ps.executeUpdate() > 0;

        } catch (SQLIntegrityConstraintViolationException dup) {
            // username/email trùng
            return false;
        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            // ❌ KHÔNG ĐÓNG connection
            try { if (ps != null) ps.close(); } catch (Exception ignored) {}
        }
        return false;
    }
}
