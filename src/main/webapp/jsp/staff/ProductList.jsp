<%@ page contentType="text/html;charset=UTF-8" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ taglib prefix="fmt" uri="http://java.sun.com/jsp/jstl/fmt" %>
<!DOCTYPE html>
<html lang="vi">
<head>
  <meta charset="UTF-8">
  <title>Danh sách sản phẩm - ST Supermarket</title>
  <link rel="stylesheet" href="${pageContext.request.contextPath}/css/staff/ProductList.css">
</head>

<body>
  <div class="container">

    <!-- ✅ Thanh trên cùng: Nút quay lại -->
    <div class="top-bar">
      <a href="${pageContext.request.contextPath}/jsp/staff/WarehouseStaffMainView.jsp" class="btn-back-top">← Quay lại trang chính</a>
    </div>

    <!-- Tiêu đề -->
    <h2>📦 Danh sách sản phẩm - ST Supermarket</h2>

    <!-- 🔍 Thanh tìm kiếm -->
    <form action="${pageContext.request.contextPath}/ProductController" method="get" class="search-bar">
      <input type="hidden" name="action" value="search">
      <input type="text" name="keyword" placeholder="🔍 Nhập tên sản phẩm cần tìm..." value="${param.keyword}">
      <button type="submit" class="btn-search">Tìm kiếm</button>
    </form>

    <!-- Bảng sản phẩm -->
    <div class="table-wrapper">
      <table class="product-table">
        <thead>
          <tr>
            <th>STT</th>  <!-- ✅ Cột STT -->
            <th>ID</th>
            <th>Tên sản phẩm</th>
            <th>Loại</th>
            <th>Đơn vị</th>
            <th>Tồn kho</th>
            <th>Giá bán (VNĐ)</th>
            <th>Thao tác</th>
          </tr>
        </thead>
        <tbody>
          <c:choose>
            <c:when test="${empty products}">
              <tr><td colspan="8" style="text-align:center;">Không tìm thấy sản phẩm nào.</td></tr>
            </c:when>
            <c:otherwise>
              <!-- ✅ varStatus="loop" dùng để lấy chỉ số vòng lặp -->
              <c:forEach items="${products}" var="p" varStatus="loop">
                <tr>
                  <td>${loop.index + 1}</td> <!-- ✅ Hiển thị STT -->
                  <td>${p.id}</td>
                  <td>${p.name}</td>
                  <td>${p.type}</td>
                  <td>${p.unit}</td>
                  <td>${p.stockQuantity}</td>
                  <td>
                    <fmt:setLocale value="vi_VN" />
                    <fmt:formatNumber value="${p.unitPrice}" type="currency" currencySymbol="₫" maxFractionDigits="0"/>
                  </td>
                  <td>
                    <a href="ProductController?action=edit&id=${p.id}" class="btn-edit">✏️ Sửa</a>
                  </td>
                </tr>
              </c:forEach>
            </c:otherwise>
          </c:choose>
        </tbody>
      </table>
    </div>
  </div>
</body>
</html>
