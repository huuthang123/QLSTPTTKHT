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
    <title>Trang chính - Khách hàng</title>
    <link rel="stylesheet" href="${pageContext.request.contextPath}/css/customer/CustomerMainView.css">
</head>

<body>
    <div class="main-container">
        <h1>🌸 Chào mừng đến với Siêu thị ST 🌸</h1>
        <h2>Xin chào, <%= user.getFullName() %>!</h2>
        

        <div class="button-group">
            <a href="${pageContext.request.contextPath}/ProductCatalogController" class="btn btn-buy">🛒 Đặt hàng trực tuyến</a>
            <a href="${pageContext.request.contextPath}/AuthController?action=logout" class="btn btn-logout">🚪 Đăng xuất</a>
        </div>
    </div>

    <footer>
        © 2025 - Supermarket ST | Hệ thống mua sắm dành cho khách hàng thân thiết
    </footer>
</body>
</html>
