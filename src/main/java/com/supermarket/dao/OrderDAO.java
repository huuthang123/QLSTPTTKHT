package com.supermarket.dao;

import com.supermarket.util.DBConnection;
import java.sql.*;
import java.time.LocalDate;

public class OrderDAO {

    public int createOnlineOrder(int customerId) {
        String sql = "INSERT INTO tblOnlineOrder(orderDate, status, Customerid) VALUES (?, ?, ?)";
        int orderId = -1;

        try (Connection c = DBConnection.getConnection();
             PreparedStatement ps = c.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {

            ps.setDate(1, Date.valueOf(LocalDate.now()));
            ps.setString(2, "Pending");
            ps.setInt(3, customerId);
            ps.executeUpdate();

            try (ResultSet rs = ps.getGeneratedKeys()) {
                if (rs.next()) orderId = rs.getInt(1);
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
        return orderId;
    }

    public void addOrderDetail(int orderId, String productId, int qty, double price) {
        String sql = "INSERT INTO tblOrderProduct(quantity, price, Productid, OnlineOrderid) VALUES (?, ?, ?, ?)";
        try (Connection c = DBConnection.getConnection();
             PreparedStatement ps = c.prepareStatement(sql)) {

            ps.setInt(1, qty);
            ps.setDouble(2, price);
            ps.setString(3, productId);
            ps.setInt(4, orderId);
            ps.executeUpdate();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
