<%@ page contentType="text/html;charset=UTF-8" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<!DOCTYPE html>
<html lang="vi">
<head>
    <meta charset="UTF-8">
    <title>Đăng nhập - QLST</title>
    <!-- liên kết file CSS riêng -->
    <link rel="stylesheet" href="${pageContext.request.contextPath}/css/login.css">
</head>

<body>
    <div class="login-container">
        <h2>Đăng nhập hệ thống siêu thị ST</h2>

        <p class="error"><c:out value="${error}"/></p>

        <form action="${pageContext.request.contextPath}/AuthController?action=login" method="post">
            <label for="username">Username</label><br>
            <input type="text" id="username" name="username" placeholder="Nhập username" required><br>

            <label for="password">Password</label><br>
            <input type="password" id="password" name="password" placeholder="Nhập mật khẩu" required><br>

            <input type="submit" value="Đăng nhập" class="btn-login">
        </form>

        <p>Chưa có tài khoản?
            <a href="${pageContext.request.contextPath}/AuthController?action=register">Đăng ký</a>
        </p>

        <p>
            <a href="${pageContext.request.contextPath}/jsp/common/index.jsp" class="btn-home">🏠 Trang chủ</a>
        </p>
    </div>

    <footer>
        © 2025 QLST - Supermarket System
    </footer>
</body>
</html>
