package com.supermarket.controller;

import com.supermarket.dao.CartDAO;
import com.supermarket.dao.ProductDAO;
import com.supermarket.model.Cart;
import com.supermarket.model.Product;
import com.supermarket.model.User;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;

import java.io.IOException;

@WebServlet("/CartController")
public class CartController extends HttpServlet {
    private final CartDAO cartDAO = new CartDAO();
    private final ProductDAO productDAO = new ProductDAO();

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse res)
            throws ServletException, IOException {

        HttpSession session = req.getSession();
        Cart cart = (Cart) session.getAttribute("cart");
        if (cart == null) {
            cart = new Cart();
            session.setAttribute("cart", cart);
        }

        User user = (User) session.getAttribute("user");
        String action = req.getParameter("action");
        String productId = req.getParameter("productId");   // ✅ productId là String
        int qty = req.getParameter("qty") != null && !req.getParameter("qty").isEmpty()
                ? Integer.parseInt(req.getParameter("qty"))
                : 1;

        // ✅ Lấy sản phẩm từ DB
        Product product = productDAO.findById(productId);
        if (product == null) {
            res.sendRedirect(req.getContextPath() + "/ProductCatalogController");
            return;
        }

        System.out.println("CartController => action=" + action + ", product=" + productId + ", qty=" + qty);

        switch (action) {
            case "add":
                cart.addProduct(product, qty);
                break;

            case "update":
                // Nếu số lượng = 0 thì xóa luôn sản phẩm khỏi giỏ
                if (qty <= 0) cart.removeProduct(product);
                else cart.updateProduct(product, qty);
                break;

            case "remove":
                cart.removeProduct(product);
                break;
        }

        // ✅ Cập nhật giỏ hàng vào session (quan trọng)
        session.setAttribute("cart", cart);

        // ✅ Nếu có user đăng nhập, đồng bộ xuống DB
        if (user != null) {
            switch (action) {
                case "add":
                case "update":
                    cartDAO.saveOrUpdateProduct(user.getId(), product, qty);
                    break;
                case "remove":
                    cartDAO.removeProduct(user.getId(), product);
                    break;
            }
        }

        // Nếu là AJAX (fetch từ JS) thì không redirect, chỉ trả mã 200
        String isAjax = req.getHeader("X-Requested-With");
        if ("XMLHttpRequest".equalsIgnoreCase(isAjax)) {
            res.setStatus(HttpServletResponse.SC_OK);
        } else {
            // ✅ Nếu không phải AJAX thì reload lại trang giỏ hàng
            res.sendRedirect(req.getContextPath() + "/jsp/customer/cart.jsp");
        }
    }

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse res)
            throws ServletException, IOException {
        req.getRequestDispatcher("/jsp/customer/cart.jsp").forward(req, res);
    }
}
