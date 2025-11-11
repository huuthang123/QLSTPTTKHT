package com.supermarket.controller;

import com.supermarket.dao.ProductDAO;
import com.supermarket.model.Product;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;
import jakarta.servlet.*;

import java.io.IOException;
import java.util.List;

@WebServlet("/ProductController")
public class ProductController extends HttpServlet {
    private final ProductDAO dao = new ProductDAO();

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse res)
            throws ServletException, IOException {

        String action = req.getParameter("action");
        if (action == null) action = "list";

        switch (action) {
            case "edit": {
                // ✅ productId bây giờ là String
                String id = req.getParameter("id");
                req.setAttribute("product", dao.findById(id));
                req.getRequestDispatcher("/jsp/staff/ProductDetail.jsp").forward(req, res);
                break;
            }

            case "search": {
                // Tìm kiếm sản phẩm theo tên hoặc loại
                String keyword = req.getParameter("keyword");
                List<Product> results = dao.search(keyword);
                req.setAttribute("products", results);
                req.setAttribute("keyword", keyword);
                req.getRequestDispatcher("/jsp/staff/ProductList.jsp").forward(req, res);
                break;
            }

            default: {
                // Hiển thị danh sách tất cả sản phẩm
                req.setAttribute("products", dao.getAllProducts());
                req.getRequestDispatcher("/jsp/staff/ProductList.jsp").forward(req, res);
                break;
            }
        }
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse res)
            throws ServletException, IOException {

        String action = req.getParameter("action");
        if ("update".equals(action)) {
            // ✅ Cập nhật thông tin sản phẩm
            Product p = new Product();
            p.setId(req.getParameter("id"));  // ✅ id là String (VD: "P01")
            p.setName(req.getParameter("name"));
            p.setType(req.getParameter("type"));
            p.setUnit(req.getParameter("unit"));
            p.setStockQuantity(Integer.parseInt(req.getParameter("stockQuantity")));
            p.setUnitPrice(Double.parseDouble(req.getParameter("unitPrice")));

            dao.update(p);
            res.sendRedirect("ProductController");
        } else {
            doGet(req, res);
        }
    }
}
