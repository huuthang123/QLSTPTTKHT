<%@ page contentType="text/html;charset=UTF-8" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ taglib prefix="fmt" uri="http://java.sun.com/jsp/jstl/fmt" %>
<!DOCTYPE html>
<html lang="vi">
<head>
    <meta charset="UTF-8">
    <title>Danh mục sản phẩm - ST Supermarket</title>
    <link rel="stylesheet" href="${pageContext.request.contextPath}/css/customer/ProductList.css">
</head>

<body>
<div class="catalog-container">
    <!-- Thanh công cụ trên đầu -->
    <div class="top-bar">
        <div class="left-buttons">
            <a href="${pageContext.request.contextPath}/jsp/customer/CustomerMainView.jsp" class="btn-back">← Trang chính</a>
        </div>

        <h1>🛍️ Danh mục sản phẩm</h1>

        <div class="right-buttons">
            <a href="${pageContext.request.contextPath}/CartController" class="btn-cart">🧺 Giỏ hàng</a>
        </div>
    </div>

    <!-- Ô tìm kiếm -->
    <form action="${pageContext.request.contextPath}/ProductCatalogController" method="get" class="search-bar">
        <input type="hidden" name="action" value="search">
        <input type="text" name="keyword" placeholder="🔍 Nhập tên sản phẩm..." value="${param.keyword}">
        <button type="submit" class="btn-search">Tìm kiếm</button>
    </form>

    <!-- Bảng sản phẩm -->
    <table class="product-table">
        <thead>
            <tr>
                <th>STT</th>           <!-- ✅ Cột số thứ tự -->
                <th>Mã SP</th>          <!-- ✅ Mã sản phẩm -->
                <th>Tên sản phẩm</th>
                <th>Giá (VNĐ)</th>
                <th>Thao tác</th>
            </tr>
        </thead>
        <tbody>
            <c:choose>
                <c:when test="${empty products}">
                    <tr><td colspan="5">Không tìm thấy sản phẩm nào.</td></tr>
                </c:when>
                <c:otherwise>
                    <c:forEach items="${products}" var="p" varStatus="loop">
                        <tr>
                            <td>${loop.index + 1}</td>    <!-- ✅ STT tự tăng -->
                            <td>${p.id}</td>              <!-- ✅ Mã sản phẩm -->
                            <td>
                                <a href="ProductCatalogController?action=detail&id=${p.id}" class="product-link">
                                    ${p.name}
                                </a>
                            </td>
                            <td>
                                <!-- ✅ Hiển thị giá định dạng Việt Nam -->
                                <fmt:formatNumber value="${p.unitPrice}" type="currency" currencySymbol="" maxFractionDigits="0"/>
                            </td>
                            <td>
                                <form action="${pageContext.request.contextPath}/CartController" method="post" class="inline-form">
                                    <input type="hidden" name="action" value="add">
                                    <input type="hidden" name="productId" value="${p.id}">
                                    <button type="submit" class="btn-add">🛒 Thêm vào giỏ</button>
                                </form>
                            </td>
                        </tr>
                    </c:forEach>
                </c:otherwise>
            </c:choose>
        </tbody>
    </table>
</div>

<footer>
    © 2025 - Siêu thị ST | Mua sắm tiện lợi cùng chúng tôi
</footer>
</body>
</html>
