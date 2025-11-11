<%@ page contentType="text/html;charset=UTF-8" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ taglib prefix="fmt" uri="http://java.sun.com/jsp/jstl/fmt" %>
<%@ page import="com.supermarket.model.Cart, com.supermarket.model.Product, java.util.Map" %>

<%
    Cart cart = (Cart) session.getAttribute("cart");
    if (cart == null) {
        cart = new Cart();
        session.setAttribute("cart", cart);
    }
    Map<Product, Integer> products = cart.getProducts();
%>

<!DOCTYPE html>
<html lang="vi">
<head>
  <meta charset="UTF-8">
  <title>Giỏ hàng của bạn - ST Supermarket</title>
  <link rel="stylesheet" href="${pageContext.request.contextPath}/css/customer/Cart.css">
  
  <script>
    // ✅ Gửi yêu cầu cập nhật số lượng qua AJAX
    async function updateQuantity(productId, newQty) {
      if (newQty < 0) newQty = 0;
      await fetch("<%=request.getContextPath()%>/CartController", {
        method: "POST",
        headers: {
          "Content-Type": "application/x-www-form-urlencoded",
          "X-Requested-With": "XMLHttpRequest"   // giúp servlet biết là request AJAX
        },
        body: "action=update&productId=" + encodeURIComponent(productId) + "&qty=" + newQty
      });
      location.reload();
    }

    // ✅ Tăng / Giảm số lượng
    function increase(productId) {
      const input = document.getElementById("qty-" + productId);
      let qty = parseInt(input.value) + 1;
      input.value = qty;
      updateQuantity(productId, qty);
    }
    function decrease(productId) {
      const input = document.getElementById("qty-" + productId);
      let qty = parseInt(input.value) - 1;
      if (qty < 0) qty = 0;
      input.value = qty;
      updateQuantity(productId, qty);
    }
  </script>
</head>

<body>
<div class="cart-container">
  <h2>🛒 Giỏ hàng của bạn</h2>

  <table class="cart-table">
    <thead>
      <tr>
        <th>STT</th>
        <th>Mã SP</th>
        <th>Tên sản phẩm</th>
        <th>Số lượng</th>
        <th>Giá (VNĐ)</th>
        <th>Thành tiền (VNĐ)</th>
        <th>Xóa</th>
      </tr>
    </thead>
    <tbody>
      <%
          if (products.isEmpty()) {
      %>
          <tr><td colspan="7" style="text-align:center;">Giỏ hàng trống.</td></tr>
      <%
          } else {
              int stt = 1;
              double total = 0;
              for (Map.Entry<Product, Integer> entry : products.entrySet()) {
                  Product p = entry.getKey();
                  int qty = entry.getValue();
                  double sub = p.getUnitPrice() * qty;
                  total += sub;
      %>
          <tr>
            <td><%= stt++ %></td>
            <td><%= p.getId() %></td>
            <td><%= p.getName() %></td>
            <td>
              <div class="quantity-box">
                <button type="button" onclick="decrease('<%=p.getId()%>')">−</button>
                <input id="qty-<%=p.getId()%>" type="number" value="<%=qty%>" readonly>
                <button type="button" onclick="increase('<%=p.getId()%>')">+</button>
              </div>
            </td>
            <td>
              <fmt:formatNumber value="<%= p.getUnitPrice() %>" type="currency" currencySymbol="" maxFractionDigits="0"/>
            </td>
            <td>
              <fmt:formatNumber value="<%= sub %>" type="currency" currencySymbol="" maxFractionDigits="0"/>
            </td>
            <td>
              <form action="<%=request.getContextPath()%>/CartController" method="post">
                <input type="hidden" name="action" value="remove">
                <input type="hidden" name="productId" value="<%=p.getId()%>">
                <button class="btn-remove" type="submit">🗑</button>
              </form>
            </td>
          </tr>
      <%
              }
      %>
      </tbody>
  </table>

  <p class="total"><b>Tổng cộng: 
    <fmt:formatNumber value="<%= total %>" type="currency" currencySymbol="₫" maxFractionDigits="0"/>
  </b></p>

  <form action="${pageContext.request.contextPath}/OrderController" method="post">
    <button type="submit" class="btn-order" <%= products.isEmpty() ? "disabled" : "" %>>✅ Đặt hàng</button>
  </form>

  <a href="${pageContext.request.contextPath}/ProductCatalogController" class="btn-back">← Tiếp tục mua sắm</a>
<%
          } // end else
%>
</div>
</body>
</html>
