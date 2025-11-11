<%@ page contentType="text/html;charset=UTF-8" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ taglib prefix="fmt" uri="http://java.sun.com/jsp/jstl/fmt" %>
<!DOCTYPE html>
<html lang="vi">
<head>
  <meta charset="UTF-8">
  <title>Chi tiết sản phẩm - ST Supermarket</title>
  <link rel="stylesheet" href="${pageContext.request.contextPath}/css/staff/ProductDetail.css">

  <script>
    // 👉 Khi nhấn "Sửa" -> bật chế độ chỉnh sửa
    function enableEdit() {
      const inputs = document.querySelectorAll('.edit-form input:not([type=hidden])');
      inputs.forEach(i => {
        if (!i.classList.contains('readonly-field')) i.removeAttribute('readonly');
      });

      // 🔁 Đổi tiêu đề & hiển thị tên sản phẩm dưới tiêu đề
      document.getElementById('title-text').textContent = '🔧 Cập nhật sản phẩm';
      document.getElementById('product-subtitle').style.display = 'block';

      document.getElementById('btn-edit').style.display = 'none';
      document.getElementById('btn-save').style.display = 'inline-block';
      document.getElementById('btn-cancel').style.display = 'inline-block';
    }

    // 👉 Khi nhấn "Huỷ" -> reload lại trang gốc
    function cancelEdit() {
      location.reload();
    }

    // 🧹 Tự ẩn thông báo sau 3 giây
    window.onload = function () {
      const msg = document.querySelector('.alert-msg');
      if (msg) setTimeout(() => msg.style.display = 'none', 3000);
    }
  </script>
</head>

<body>
  <div class="container">

    <!-- 🔙 Nút quay lại -->
    <div class="top-bar">
      <a href="${pageContext.request.contextPath}/ProductController" class="btn-back-top">← Quay lại danh sách</a>
    </div>

    <!-- 🏷️ Tiêu đề -->
    <h2 id="title-text">🛠️ Thông tin sản phẩm</h2>
    <h3 id="product-subtitle" class="product-name" style="display:none;">🔹 ${product.name}</h3>

    <!-- ✅ Thông báo cập nhật -->
    <c:if test="${not empty message}">
      <div class="alert-msg">${message}</div>
    </c:if>

    <form action="${pageContext.request.contextPath}/ProductController" method="post" class="edit-form">
      <input type="hidden" name="action" value="update">

      <!-- 🧾 Mã sản phẩm -->
      <label for="id">Mã sản phẩm:</label>
      <input type="text" id="id_display" value="${product.id}" readonly class="readonly-field">
      <input type="hidden" id="id" name="id" value="${product.id}">

      <!-- 📦 Tên sản phẩm -->
      <label for="name">Tên sản phẩm:</label>
      <input type="text" id="name" name="name" value="${product.name}" readonly required>

      <!-- 📂 Loại sản phẩm -->
      <label for="type">Loại sản phẩm:</label>
      <input type="text" id="type" name="type" value="${product.type}" readonly>

      <!-- ⚖️ Đơn vị -->
      <label for="unit">Đơn vị:</label>
      <input type="text" id="unit" name="unit" value="${product.unit}" readonly>

      <!-- 📊 Số lượng tồn -->
      <label for="stockQuantity">Số lượng tồn:</label>
      <input type="number" id="stockQuantity" name="stockQuantity" value="${product.stockQuantity}" readonly required>

      <!-- 💰 Giá bán -->
      <label for="unitPrice">Giá bán (VNĐ):</label>
      <%-- ✅ formatNumber để ép kiểu số, không thêm dấu . hoặc ₫ --%>
      <fmt:formatNumber value="${product.unitPrice}" type="number" maxFractionDigits="0" var="plainPrice" />
      <input type="text" id="unitPrice" name="unitPrice" value="${plainPrice}" readonly required>

      <!-- 🔘 Nút hành động -->
      <div class="actions">
        <button type="button" id="btn-edit" class="btn-edit" onclick="enableEdit()">✏️ Sửa</button>
        <button type="submit" id="btn-save" class="btn-save" style="display:none;">💾 Lưu thay đổi</button>
        <button type="button" id="btn-cancel" class="btn-cancel" style="display:none;" onclick="cancelEdit()">❌ Huỷ</button>
      </div>
    </form>
  </div>
</body>
</html>
