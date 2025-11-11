package com.supermarket.dao;

import com.supermarket.model.Product;
import com.supermarket.util.DBConnection;

import java.sql.*;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;

public class ProductDAO {

    // Lấy toàn bộ sản phẩm (cho staff & catalog)
    public List<Product> findAll() {
        List<Product> list = new ArrayList<>();
        String sql = "SELECT * FROM tblProduct ORDER BY id DESC";
        try (Connection c = DBConnection.getConnection();
             Statement st = c.createStatement();
             ResultSet rs = st.executeQuery(sql)) {
            while (rs.next()) list.add(map(rs));
        } catch (Exception e) {
            e.printStackTrace();
        }
        return list;
    }

    // Tìm theo id
    public Product findById(String id) {
        String sql = "SELECT * FROM tblProduct WHERE id = ?";
        try (Connection c = DBConnection.getConnection();
             PreparedStatement ps = c.prepareStatement(sql)) {
            ps.setString(1, id);
            ResultSet rs = ps.executeQuery();
            if (rs.next()) return map(rs);
        } catch (Exception e) {
            e.printStackTrace();
        }
        return null;
    }

    // Tìm nhiều sản phẩm (giỏ hàng)
    public List<Product> findByIds(Collection<String> ids) {
        if (ids == null || ids.isEmpty()) return List.of();
        StringBuilder in = new StringBuilder();
        ids.forEach(i -> in.append("?,")); // ?, ?, ?, ...
        in.setLength(in.length() - 1);

        String sql = "SELECT * FROM tblProduct WHERE id IN (" + in + ")";
        try (Connection c = DBConnection.getConnection();
             PreparedStatement ps = c.prepareStatement(sql)) {
            int idx = 1;
            for (String i : ids) ps.setString(idx++, i);
            ResultSet rs = ps.executeQuery();
            List<Product> list = new ArrayList<>();
            while (rs.next()) list.add(map(rs));
            return list;
        } catch (Exception e) {
            e.printStackTrace();
        }
        return List.of();
    }

    // Tìm kiếm theo tên / loại
    public List<Product> search(String keyword) {
        List<Product> list = new ArrayList<>();
        String kw = "%" + (keyword == null ? "" : keyword.trim()) + "%";
        String sql = "SELECT * FROM tblProduct WHERE LOWER(name) LIKE LOWER(?) OR LOWER(type) LIKE LOWER(?) ORDER BY name";
        try (Connection c = DBConnection.getConnection();
             PreparedStatement ps = c.prepareStatement(sql)) {
            ps.setString(1, kw);
            ps.setString(2, kw);
            ResultSet rs = ps.executeQuery();
            while (rs.next()) list.add(map(rs));
        } catch (Exception e) {
            e.printStackTrace();
        }
        return list;
    }

    // ✅ Cập nhật sản phẩm
    public boolean update(Product p) {
        String sql = "UPDATE tblProduct SET name=?, type=?, unit=?, stockQuantity=?, unitPrice=? WHERE id=?";
        try (Connection c = DBConnection.getConnection();
             PreparedStatement ps = c.prepareStatement(sql)) {

            System.out.println("🔹 Updating Product ID: " + p.getId());
            System.out.println("  Name=" + p.getName() + ", Type=" + p.getType() +
                               ", Unit=" + p.getUnit() + ", Stock=" + p.getStockQuantity() +
                               ", Price=" + p.getUnitPrice());

            ps.setString(1, p.getName());
            ps.setString(2, p.getType());
            ps.setString(3, p.getUnit());
            ps.setInt(4, p.getStockQuantity());
            ps.setDouble(5, p.getUnitPrice());
            ps.setString(6, p.getId());
            return ps.executeUpdate() > 0;

        } catch (Exception e) {
            e.printStackTrace();
        }
        return false;
    }

    // Giảm tồn kho
    public boolean decreaseStock(String productId, int qty) {
        String sql = "UPDATE tblProduct SET stockQuantity = stockQuantity - ? WHERE id = ? AND stockQuantity >= ?";
        try (Connection c = DBConnection.getConnection();
             PreparedStatement ps = c.prepareStatement(sql)) {
            ps.setInt(1, qty);
            ps.setString(2, productId);
            ps.setInt(3, qty);
            return ps.executeUpdate() > 0;
        } catch (Exception e) {
            e.printStackTrace();
        }
        return false;
    }

    // Mapping từ ResultSet → Product
    private Product map(ResultSet rs) throws Exception {
        Product p = new Product();
        p.setId(rs.getString("id"));
        p.setName(rs.getString("name"));
        p.setType(rs.getString("type"));
        p.setUnit(rs.getString("unit"));
        p.setStockQuantity(rs.getInt("stockQuantity"));
        p.setUnitPrice(rs.getDouble("unitPrice"));
        return p;
    }

    public List<Product> getAllProducts() {
        return findAll();
    }
}
