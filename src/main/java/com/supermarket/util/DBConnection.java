package com.supermarket.util;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DBConnection {

    private static final String URL =
        "jdbc:mysql://localhost:3306/supermarket_db"
      + "?useSSL=false"
      + "&serverTimezone=UTC"
      + "&allowPublicKeyRetrieval=true"
      + "&autoReconnect=true"
      + "&characterEncoding=utf8";

    private static final String USER = "root";      // chỉnh theo máy bạn
    private static final String PASS = "123123";    // mật khẩu MySQL của bạn

    // ✳️ Giữ một connection duy nhất
    private static Connection connection = null;

    public static synchronized Connection getConnection() {
        try {
            // Nếu connection chưa tạo hoặc đã bị đóng → mở lại
            if (connection == null || connection.isClosed()) {
                Class.forName("com.mysql.cj.jdbc.Driver");
                connection = DriverManager.getConnection(URL, USER, PASS);
                System.out.println("✅ Database connected.");
            }
        } catch (SQLException e) {
            System.err.println("❌ SQL Connection error: " + e.getMessage());
        } catch (ClassNotFoundException e) {
            System.err.println("❌ MySQL Driver not found: " + e.getMessage());
        }
        return connection;
    }

    // ✳️ Không dùng close thường xuyên, chỉ đóng khi tắt ứng dụng
    public static synchronized void closeConnection() {
        if (connection != null) {
            try {
                connection.close();
                connection = null;
                System.out.println("🔒 Database connection closed.");
            } catch (SQLException e) {
                e.printStackTrace();
            }
        }
    }
}
