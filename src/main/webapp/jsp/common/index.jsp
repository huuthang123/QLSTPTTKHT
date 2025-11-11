<%@ page contentType="text/html;charset=UTF-8" %>
<!DOCTYPE html>
<html lang="vi">
<head>
    <meta charset="UTF-8">
    <title>Supermarket System</title>
    <!-- liên kết tới file css -->
    <link rel="stylesheet" href="${pageContext.request.contextPath}/css/style.css">
</head>

<body>
    <h2>🌟 Xin chào bạn đến với hệ thống siêu thị ST 🌟</h2>
    <p>
        <a href="${pageContext.request.contextPath}/AuthController">Đăng nhập</a>
        <a href="${pageContext.request.contextPath}/AuthController?action=register">Đăng kí</a>
        <a href="${pageContext.request.contextPath}/ProductCatalogController">Xem sản phẩm</a>
    </p>

    <footer>
        © 2025 QLST - Supermarket System 
    </footer>
</body>
</html>
