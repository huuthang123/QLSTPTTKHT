package com.supermarket.controller;

import com.supermarket.dao.OrderDAO;
import com.supermarket.dao.CartDAO;
import com.supermarket.model.Cart;
import com.supermarket.model.Product;
import com.supermarket.model.User;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;

import java.io.IOException;
import java.util.LinkedHashMap;
import java.util.Map;

@WebServlet("/OrderController")
public class OrderController extends HttpServlet {
    private final OrderDAO orderDAO = new OrderDAO();
    private final CartDAO cartDAO = new CartDAO();

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse res)
            throws ServletException, IOException {

        HttpSession session = req.getSession();
        User user = (User) session.getAttribute("user");
        Cart cart = (Cart) session.getAttribute("cart");

        if (user == null || !"Customer".equalsIgnoreCase(user.getRole())
                || cart == null || cart.getProducts().isEmpty()) {
            res.sendRedirect(req.getContextPath() + "/ProductCatalogController");
            return;
        }

        // ✅ Sao chép lại sản phẩm trước khi xóa giỏ
        Map<Product, Integer> orderedProducts = new LinkedHashMap<>(cart.getProducts());

        // ✅ Tính tổng tiền
        double total = 0;
        for (Map.Entry<Product, Integer> entry : orderedProducts.entrySet()) {
            total += entry.getKey().getUnitPrice() * entry.getValue();
        }

        // ✅ Tạo đơn hàng
        int orderId = orderDAO.createOnlineOrder(user.getId());
        if (orderId > 0) {
            for (Map.Entry<Product, Integer> entry : orderedProducts.entrySet()) {
                orderDAO.addOrderDetail(orderId,
                        entry.getKey().getId(),
                        entry.getValue(),
                        entry.getKey().getUnitPrice());
            }

            // 🧹 Xóa giỏ hàng thật trong session và DB
            cart.clear();
            cartDAO.clearCart(user.getId());

            // ✅ Gửi dữ liệu bản sao sang JSP
            req.setAttribute("orderId", orderId);
            req.setAttribute("total", total);
            req.setAttribute("orderedProducts", orderedProducts);

            req.getRequestDispatcher("/jsp/customer/OrderConfirmation.jsp").forward(req, res);
        } else {
            res.sendRedirect(req.getContextPath() + "/jsp/customer/cart.jsp");
        }
    }
}
