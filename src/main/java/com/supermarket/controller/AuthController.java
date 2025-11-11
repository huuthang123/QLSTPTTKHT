package com.supermarket.controller;

import com.supermarket.dao.UserDAO;
import com.supermarket.dao.CartDAO;      // ✅ thêm dòng này
import com.supermarket.model.User;
import com.supermarket.model.Cart;       // ✅ thêm dòng này
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;
import jakarta.servlet.*;

import java.io.IOException;

@WebServlet("/AuthController")
public class AuthController extends HttpServlet {
    private final UserDAO dao = new UserDAO();

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse res)
            throws ServletException, IOException {
        String action = req.getParameter("action");

        if ("register".equals(action)) {
            req.getRequestDispatcher("/jsp/common/register.jsp").forward(req, res);
        } 
        else if ("logout".equals(action)) {
            req.getSession().invalidate();
            res.sendRedirect(req.getContextPath() + "/jsp/common/login.jsp");
        } 
        else {
            req.getRequestDispatcher("/jsp/common/login.jsp").forward(req, res);
        }
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse res)
            throws ServletException, IOException {

        String action = req.getParameter("action");
        if ("login".equals(action)) {
            handleLogin(req, res);
        } 
        else if ("register".equals(action)) {
            handleRegister(req, res);
        }
    }

    // ========================= LOGIN =========================
    private void handleLogin(HttpServletRequest req, HttpServletResponse res)
            throws ServletException, IOException {

        String username = req.getParameter("username");
        String password = req.getParameter("password");

        // gọi UserDAO để kiểm tra user
        User user = dao.login(username, password);

        if (user == null) {
            req.setAttribute("error", "Sai tài khoản hoặc mật khẩu!");
            req.getRequestDispatcher("/jsp/common/login.jsp").forward(req, res);
            return;
        }

        // ✅ lưu thông tin user vào session
        HttpSession session = req.getSession();
        session.setAttribute("user", user);

        // ✅ nếu là Customer, load giỏ hàng từ DB
        if ("Customer".equalsIgnoreCase(user.getRole())) {
            CartDAO cartDAO = new CartDAO();
            Cart userCart = cartDAO.loadCart(user.getId());
            session.setAttribute("cart", userCart);
        }

        // ✅ điều hướng theo role
        if ("Customer".equalsIgnoreCase(user.getRole())) {
            res.sendRedirect(req.getContextPath() + "/jsp/customer/CustomerMainView.jsp");
        } else {
            res.sendRedirect(req.getContextPath() + "/jsp/staff/WarehouseStaffMainView.jsp");
        }
    }

    // ========================= REGISTER =========================
    private void handleRegister(HttpServletRequest req, HttpServletResponse res)
            throws ServletException, IOException {

        String fullname = req.getParameter("fullname");
        String username = req.getParameter("username");
        String email = req.getParameter("email");
        String password = req.getParameter("password");

        boolean ok = dao.registerCustomer(fullname, username, email, password);

        if (ok) {
            req.setAttribute("msg", "Đăng ký thành công! Hãy đăng nhập.");
            req.getRequestDispatcher("/jsp/common/login.jsp").forward(req, res);
        } else {
            req.setAttribute("error", "Đăng ký thất bại (Username hoặc email có thể đã tồn tại).");
            req.getRequestDispatcher("/jsp/common/register.jsp").forward(req, res);
        }
    }
}
