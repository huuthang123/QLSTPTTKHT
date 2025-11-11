package com.supermarket.dao;

import com.supermarket.model.Cart;
import com.supermarket.model.Product;
import com.supermarket.util.DBConnection;

import java.sql.*;
import java.util.Map;

public class CartDAO {

    private final ProductDAO productDAO = new ProductDAO();

    // ✅ Thêm hoặc cập nhật sản phẩm trong DB
    public void saveOrUpdateProduct(int customerId, Product product, int quantity) {
        String checkSql = "SELECT Quantity FROM tblCart WHERE CustomerId=? AND ProductId=?";
        String insertSql = "INSERT INTO tblCart(CustomerId, ProductId, Quantity) VALUES (?, ?, ?)";
        String updateSql = "UPDATE tblCart SET Quantity=? WHERE CustomerId=? AND ProductId=?";

        try (Connection conn = DBConnection.getConnection()) {
            PreparedStatement check = conn.prepareStatement(checkSql);
            check.setInt(1, customerId);
            check.setString(2, product.getId());
            ResultSet rs = check.executeQuery();

            if (rs.next()) {
                PreparedStatement ps = conn.prepareStatement(updateSql);
                ps.setInt(1, quantity);
                ps.setInt(2, customerId);
                ps.setString(3, product.getId());
                ps.executeUpdate();
            } else {
                PreparedStatement ps = conn.prepareStatement(insertSql);
                ps.setInt(1, customerId);
                ps.setString(2, product.getId());
                ps.setInt(3, quantity);
                ps.executeUpdate();
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    // ✅ Xóa sản phẩm khỏi giỏ hàng
    public void removeProduct(int customerId, Product product) {
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement("DELETE FROM tblCart WHERE CustomerId=? AND ProductId=?")) {
            ps.setInt(1, customerId);
            ps.setString(2, product.getId());
            ps.executeUpdate();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    // ✅ Xóa toàn bộ giỏ hàng
    public void clearCart(int customerId) {
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement("DELETE FROM tblCart WHERE CustomerId=?")) {
            ps.setInt(1, customerId);
            ps.executeUpdate();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    // ✅ Load giỏ hàng từ DB (Product + Quantity)
    public Cart loadCart(int customerId) {
        Cart cart = new Cart();
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement("SELECT ProductId, Quantity FROM tblCart WHERE CustomerId=?")) {
            ps.setInt(1, customerId);
            ResultSet rs = ps.executeQuery();
            while (rs.next()) {
                String productId = rs.getString("ProductId");
                Product p = productDAO.findById(productId);
                if (p != null) {
                    cart.addProduct(p, rs.getInt("Quantity"));
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return cart;
    }

    // ✅ Ghi lại toàn bộ giỏ hàng xuống DB
    public void syncCartToDB(int customerId, Cart cart) {
        if (cart == null || cart.getProducts().isEmpty()) return;
        try (Connection conn = DBConnection.getConnection()) {
            String sql = "REPLACE INTO tblCart(CustomerId, ProductId, Quantity) VALUES (?, ?, ?)";
            PreparedStatement ps = conn.prepareStatement(sql);
            for (Map.Entry<Product, Integer> entry : cart.getProducts().entrySet()) {
                ps.setInt(1, customerId);
                ps.setString(2, entry.getKey().getId());
                ps.setInt(3, entry.getValue());
                ps.addBatch();
            }
            ps.executeBatch();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
