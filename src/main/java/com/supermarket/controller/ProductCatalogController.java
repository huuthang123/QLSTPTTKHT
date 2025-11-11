package com.supermarket.controller;

import com.supermarket.dao.ProductDAO;
import com.supermarket.model.Product;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;
import jakarta.servlet.*;

import java.io.IOException;
import java.util.List;

@WebServlet("/ProductCatalogController")
public class ProductCatalogController extends HttpServlet {
    private final ProductDAO dao = new ProductDAO();

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse res)
            throws ServletException, IOException {

        String action = req.getParameter("action");
        if (action == null) action = "list";

        switch (action) {
            case "detail": {
                // ✅ productId là String
                String id = req.getParameter("id");
                Product p = dao.findById(id);
                req.setAttribute("product", p);
                req.getRequestDispatcher("/jsp/customer/ProductDetail.jsp").forward(req, res);
                break;
            }

            case "search": {
                String keyword = req.getParameter("keyword");
                List<Product> results = dao.search(keyword);
                req.setAttribute("products", results);
                req.setAttribute("keyword", keyword);
                req.getRequestDispatcher("/jsp/customer/ProductList.jsp").forward(req, res);
                break;
            }

            default: {
                List<Product> all = dao.getAllProducts(); // ✅ đồng bộ tên hàm DAO
                req.setAttribute("products", all);
                req.getRequestDispatcher("/jsp/customer/ProductList.jsp").forward(req, res);
                break;
            }
        }
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse res)
            throws ServletException, IOException {
        doGet(req, res);
    }
}
