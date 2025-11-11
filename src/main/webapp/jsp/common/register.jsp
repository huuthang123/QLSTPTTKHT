<%@ page contentType="text/html;charset=UTF-8" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<html>
<head><title>Register</title></head>
<body>
<h2>Đăng ký khách hàng</h2>
<p style="color:green"><c:out value="${msg}"/></p>
<p style="color:red"><c:out value="${error}"/></p>
<form action="${pageContext.request.contextPath}/AuthController?action=register" method="post">
  Họ tên: <input type="text" name="fullname" required><br>
  Username: <input type="text" name="username" required><br>
  Email: <input type="email" name="email" required><br>
  Mật khẩu: <input type="password" name="password" required><br>
  <input type="submit" value="Đăng ký">
</form>
<p><a href="${pageContext.request.contextPath}/AuthController">Đăng nhập</a></p>
</body>
</html>
