<%@ page contentType="text/html;charset=UTF-8" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ taglib prefix="fmt" uri="http://java.sun.com/jsp/jstl/fmt" %>  <%-- ✅ thêm để định dạng giá tiền --%>
<!DOCTYPE html>
<html lang="vi">
<head>
    <meta charset="UTF-8">
    <title>Chi tiết sản phẩm - ${product.name}</title>
    <link rel="stylesheet" href="${pageContext.request.contextPath}/css/customer/ProductDetail.css">
</head>

<body>
<div class="detail-container">
    <!-- Thanh trên cùng -->
    <div class="top-bar">
        <div class="left-buttons">
            <a href="${pageContext.request.contextPath}/ProductCatalogController" class="btn-back">← Quay lại danh mục</a>
        </div>
        <h1>Chi tiết sản phẩm</h1>
        <div class="right-buttons">
            <a href="${pageContext.request.contextPath}/CartController" class="btn-cart">🧺 Giỏ hàng</a>
        </div>
    </div>

    <!-- Nội dung chi tiết -->
    <div class="product-detail">
        <h2>${product.name}</h2>
        <p><b>Mã sản phẩm:</b> ${product.id}</p>
        <p><b>Loại:</b> ${product.type}</p>
        <p><b>Đơn vị:</b> ${product.unit}</p>

        <p><b>Giá:</b>
            <span class="price">
                <fmt:formatNumber value="${product.unitPrice}" type="currency" currencySymbol="₫" maxFractionDigits="0"/>
            </span>
        </p>

        <form action="${pageContext.request.contextPath}/CartController" method="post" class="add-form">
            <input type="hidden" name="action" value="add">
            <input type="hidden" name="productId" value="${product.id}">
            <button type="submit" class="btn-add">🛒 Thêm vào giỏ hàng</button>
        </form>
    </div>
</div>

<footer>
    © 2025 - Siêu thị ST | Nhanh chóng, tiện lợi, tiết kiệm
</footer>
</body>
</html>
