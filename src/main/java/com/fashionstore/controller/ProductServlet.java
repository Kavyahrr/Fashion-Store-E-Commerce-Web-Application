package com.fashionstore.controller;

import java.io.IOException;
import java.math.BigDecimal;
import java.sql.SQLException;
import java.util.List;

import com.fashionstore.dao.CategoryDAO;
import com.fashionstore.dao.ProductDAO;
import com.fashionstore.dao.impl.CategoryDAOImpl;
import com.fashionstore.dao.impl.ProductDAOImpl;
import com.fashionstore.model.Category;
import com.fashionstore.model.Product;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet("/products")
public class ProductServlet extends HttpServlet {
    private static final long serialVersionUID = 1L;

    private ProductDAO productDAO;
    private CategoryDAO categoryDAO;

    @Override
    public void init() throws ServletException {
        productDAO = new ProductDAOImpl();
        categoryDAO = new CategoryDAOImpl();
    }

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        try {
            Integer categoryId = parseInteger(request.getParameter("categoryId"));
            BigDecimal minPrice = parseBigDecimal(request.getParameter("minPrice"));
            BigDecimal maxPrice = parseBigDecimal(request.getParameter("maxPrice"));
            String size = cleanParam(request.getParameter("size"));
            String sortBy = cleanParam(request.getParameter("sortBy"));

            List<Product> products;

            if (categoryId != null || size != null || minPrice != null || maxPrice != null || sortBy != null) {
                products = productDAO.filterProducts(categoryId, size, minPrice, maxPrice, sortBy);
            } else {
                products = productDAO.getAllProducts();
            }

            List<Category> categories = categoryDAO.getAllCategories();

            request.setAttribute("products", products);
            request.setAttribute("categories", categories);

            request.setAttribute("selectedCategoryId", categoryId);
            request.setAttribute("selectedSize", size);
            request.setAttribute("selectedMinPrice", minPrice);
            request.setAttribute("selectedMaxPrice", maxPrice);
            request.setAttribute("selectedSortBy", sortBy);

            request.setAttribute("pageCss", "product.css");

            request.getRequestDispatcher("/WEB-INF/views/products.jsp").forward(request, response);

        } catch (SQLException e) {
            throw new ServletException("Unable to load products", e);
        }
    }

    private Integer parseInteger(String value) {
        try {
            if (value == null || value.trim().isEmpty()) {
                return null;
            }
            return Integer.parseInt(value.trim());
        } catch (NumberFormatException e) {
            return null;
        }
    }

    private BigDecimal parseBigDecimal(String value) {
        try {
            if (value == null || value.trim().isEmpty()) {
                return null;
            }
            return new BigDecimal(value.trim());
        } catch (NumberFormatException e) {
            return null;
        }
    }

    private String cleanParam(String value) {
        if (value == null || value.trim().isEmpty()) {
            return null;
        }
        return value.trim();
    }
}
