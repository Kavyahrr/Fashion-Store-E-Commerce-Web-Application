package com.fashionstore.controller;

import java.io.IOException;
import java.io.PrintWriter;
import java.math.BigDecimal;
import java.util.List;

import com.fashionstore.dao.CategoryDAO;
import com.fashionstore.dao.ProductDAO;
import com.fashionstore.dao.ProductSizeDAO;
import com.fashionstore.dao.UserDAO;
import com.fashionstore.dao.impl.CategoryDAOImpl;
import com.fashionstore.dao.impl.ProductDAOImpl;
import com.fashionstore.dao.impl.ProductSizeDAOImpl;
import com.fashionstore.dao.impl.UserDAOImpl;
import com.fashionstore.model.Category;
import com.fashionstore.model.Product;
import com.fashionstore.model.ProductSize;
import com.fashionstore.model.User;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet("/dao-test")
public class DAOTestServlet extends HttpServlet {
    private static final long serialVersionUID = 1L;

    private UserDAO userDAO;
    private CategoryDAO categoryDAO;
    private ProductDAO productDAO;
    private ProductSizeDAO productSizeDAO;

    @Override
    public void init() throws ServletException {
        userDAO = new UserDAOImpl();
        categoryDAO = new CategoryDAOImpl();
        productDAO = new ProductDAOImpl();
        productSizeDAO = new ProductSizeDAOImpl();
    }

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        response.setContentType("text/html");
        PrintWriter out = response.getWriter();

        try {
            out.println("<html>");
            out.println("<head>");
            out.println("<title>DAO Test</title>");
            out.println("</head>");
            out.println("<body>");

            out.println("<h1>DAO Test Page</h1>");

            out.println("<h2>User Test</h2>");
            User user = userDAO.getUserByEmail("ammu@example.com");

            if (user != null) {
                out.println("<p>User Found: " + user.getName() + " - " + user.getEmail() + "</p>");
            } else {
                out.println("<p>User not found</p>");
            }

            out.println("<h2>Categories</h2>");
            List<Category> categories = categoryDAO.getAllCategories();

            if (categories.isEmpty()) {
                out.println("<p>No categories found</p>");
            } else {
                for (Category category : categories) {
                    out.println("<p>" + category.getCategoryId() + " - " + category.getCategoryName() + "</p>");
                }
            }

            out.println("<h2>Products</h2>");
            List<Product> products = productDAO.getAllProducts();

            if (products.isEmpty()) {
                out.println("<p>No products found</p>");
            } else {
                for (Product product : products) {
                    out.println("<p>");
                    out.println(product.getProductId() + " - ");
                    out.println(product.getProductName() + " - ");
                    out.println("Rs. " + product.getPrice());
                    out.println("</p>");
                }
            }

            out.println("<h2>Sizes for Product ID 1</h2>");
            List<ProductSize> sizes = productSizeDAO.getSizesByProductId(1);

            if (sizes.isEmpty()) {
                out.println("<p>No sizes found for Product ID 1</p>");
            } else {
                for (ProductSize size : sizes) {
                    out.println("<p>");
                    out.println("Size: " + size.getSize() + ", Stock: " + size.getStockQuantity());
                    out.println("</p>");
                }
            }

            out.println("<h2>Filter Products: Size M, Price 500 to 2000</h2>");
            List<Product> filteredProducts = productDAO.filterProducts(
                    null,
                    "M",
                    new BigDecimal("500"),
                    new BigDecimal("2000"),
                    "price_low_high"
            );

            if (filteredProducts.isEmpty()) {
                out.println("<p>No filtered products found</p>");
            } else {
                for (Product product : filteredProducts) {
                    out.println("<p>");
                    out.println(product.getProductName() + " - Rs. " + product.getPrice());
                    out.println("</p>");
                }
            }

            out.println("</body>");
            out.println("</html>");

        } catch (Exception e) {
            out.println("<h2>Error while testing DAO</h2>");
            out.println("<pre>");
            e.printStackTrace(out);
            out.println("</pre>");
        }
    }
}
