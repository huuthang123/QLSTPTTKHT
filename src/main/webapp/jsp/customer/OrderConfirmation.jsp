<%@ page contentType="text/html;charset=UTF-8" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ taglib prefix="fmt" uri="http://java.sun.com/jsp/jstl/fmt" %>
<fmt:setLocale value="vi_VN" />

<!DOCTYPE html>
<html lang="vi">
<head>
  <meta charset="UTF-8">
  <title>Đặt hàng thành công - ST Supermarket</title>
  <link rel="stylesheet" href="${pageContext.request.contextPath}/css/customer/OrderConfirmation.css">
</head>

<body>
  <div class="confirm-container">
    <h1>🎉 Đặt hàng thành công!</h1>

    <!-- 🧾 Thông tin đơn hàng -->
    <div class="order-info">
      <p>Mã đơn hàng của bạn: <b>#${orderId}</b></p>
      <p>Ngày đặt hàng: 
        <b><fmt:formatDate value="<%= new java.util.Date() %>" pattern="dd/MM/yyyy" /></b>
      </p>
      <p>Trạng thái đơn hàng: 
        <b class="status">Đang xử lý</b>
      </p>
    </div>

    <!-- ✅ Danh sách sản phẩm -->
    <table class="product-table">
      <thead>
        <tr>
          <th>STT</th>
          <th>Mã SP</th>
          <th>Tên sản phẩm</th>
          <th>Giá (VNĐ)</th>
          <th>Số lượng</th>
          <th>Thành tiền (VNĐ)</th>
        </tr>
      </thead>
      <tbody>
        <c:choose>
          <c:when test="${empty orderedProducts}">
            <tr><td colspan="6" class="empty">Không có sản phẩm nào trong đơn hàng.</td></tr>
          </c:when>
          <c:otherwise>
            <c:forEach items="${orderedProducts}" var="entry" varStatus="loop">
              <tr>
                <td>${loop.index + 1}</td>
                <td>${entry.key.id}</td>
                <td>${entry.key.name}</td>
                <td>
                  <fmt:formatNumber value="${entry.key.unitPrice}" type="number" maxFractionDigits="0"/>
                </td>
                <td>${entry.value}</td>
                <td>
                  <fmt:formatNumber value="${entry.key.unitPrice * entry.value}" type="number" maxFractionDigits="0"/>
                </td>
              </tr>
            </c:forEach>
          </c:otherwise>
        </c:choose>
      </tbody>
    </table>

    <!-- ✅ Tổng tiền -->
    <p class="total">
      <b>Tổng tiền thanh toán: 
        <fmt:formatNumber value="${total}" type="number" maxFractionDigits="0"/> ₫
      </b>
    </p>

    <!-- ✅ Các nút điều hướng -->
    <div class="actions">
      <a href="${pageContext.request.contextPath}/ProductCatalogController" class="btn">← Tiếp tục mua sắm</a>
      <a href="${pageContext.request.contextPath}/jsp/customer/CustomerMainView.jsp" class="btn">🏠 Trang chính</a>
    </div>
  </div>
</body>
</html>
