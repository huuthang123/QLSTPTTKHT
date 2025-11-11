<%@ page contentType="text/html;charset=UTF-8" %>
<%@ page import="com.supermarket.model.User" %>
<%
  User user = (User) session.getAttribute("user");
  if (user == null) { 
      response.sendRedirect(request.getContextPath() + "/AuthController"); 
      return; 
  }
%>

<!DOCTYPE html>
<html lang="vi">
<head>
  <meta charset="UTF-8">
  <title>Trang chính - Nhân viên</title>
  <link rel="stylesheet" href="${pageContext.request.contextPath}/css/staff/WarehouseStaffMainView.css">
</head>
<body>
  <div class="main-container">
    <header>
      <h1>🏢 Hệ thống quản lý siêu thị ST</h1>
      <p class="welcome">Xin chào, <b><%= user.getFullName() %></b> (<%= user.getRole() %>)</p>
    </header>

    <nav class="menu">
      <a href="${pageContext.request.contextPath}/ProductController" class="btn">📦 Cập nhật thông tin sản phẩm</a>
      <a href="${pageContext.request.contextPath}/AuthController?action=logout" class="btn logout">🚪 Đăng xuất</a>
    </nav>

    <footer>
      © 2025 - ST Supermarket | Trang quản lý dành cho nhân viên
    </footer>
  </div>
</body>
</html>
