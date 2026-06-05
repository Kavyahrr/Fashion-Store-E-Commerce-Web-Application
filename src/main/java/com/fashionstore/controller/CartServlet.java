package com.fashionstore.controller;

import java.io.IOException;
import java.math.BigDecimal;
import java.sql.SQLException;
import java.util.List;

import com.fashionstore.dao.CartDAO;
import com.fashionstore.dao.ProductSizeDAO;
import com.fashionstore.dao.impl.CartDAOImpl;
import com.fashionstore.dao.impl.ProductSizeDAOImpl;
import com.fashionstore.model.Cart;
import com.fashionstore.model.CartItem;
import com.fashionstore.model.CartItemDetails;
import com.fashionstore.model.ProductSize;
import com.fashionstore.model.User;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

@WebServlet("/cart")
public class CartServlet extends HttpServlet {
    private static final long serialVersionUID = 1L;

    private CartDAO cartDAO;
    private ProductSizeDAO productSizeDAO;

    @Override
    public void init() throws ServletException {
        cartDAO = new CartDAOImpl();
        productSizeDAO = new ProductSizeDAOImpl();
    }

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        HttpSession session = request.getSession(false);

        if (session == null || session.getAttribute("loggedInUser") == null) {
            response.sendRedirect(request.getContextPath() + "/login");
            return;
        }

        User loggedInUser = (User) session.getAttribute("loggedInUser");

        try {
            Cart cart = getOrCreateCart(loggedInUser.getUserId());

            List<CartItemDetails> cartItems = cartDAO.getCartItemDetails(cart.getCartId());
            BigDecimal cartTotal = cartDAO.getCartTotal(cart.getCartId());

            request.setAttribute("cart", cart);
            request.setAttribute("cartItems", cartItems);
            request.setAttribute("cartTotal", cartTotal);
            request.setAttribute("pageCss", "cart.css");

            request.getRequestDispatcher("/WEB-INF/views/cart.jsp").forward(request, response);

        } catch (SQLException e) {
            throw new ServletException("Unable to load cart", e);
        }
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        HttpSession session = request.getSession(false);

        if (session == null || session.getAttribute("loggedInUser") == null) {
            response.sendRedirect(request.getContextPath() + "/login");
            return;
        }

        String action = request.getParameter("action");

        try {
            if ("update".equals(action)) {
                updateCartItem(request);
            } else if ("remove".equals(action)) {
                removeCartItem(request);
            } else {
                addCartItem(request, session);
            }

            response.sendRedirect(request.getContextPath() + "/cart");

        } catch (NumberFormatException e) {
            response.sendRedirect(request.getContextPath() + "/products");
        } catch (SQLException e) {
            throw new ServletException("Unable to process cart request", e);
        }
    }

    private void addCartItem(HttpServletRequest request, HttpSession session) throws SQLException {
        User loggedInUser = (User) session.getAttribute("loggedInUser");

        int productId = Integer.parseInt(request.getParameter("productId"));
        int sizeId = Integer.parseInt(request.getParameter("sizeId"));
        int quantity = Integer.parseInt(request.getParameter("quantity"));

        if (quantity <= 0) {
            quantity = 1;
        }

        ProductSize productSize = productSizeDAO.getProductSizeById(sizeId);

        if (productSize == null || productSize.getStockQuantity() < quantity) {
            return;
        }

        Cart cart = getOrCreateCart(loggedInUser.getUserId());

        CartItem cartItem = new CartItem(
                cart.getCartId(),
                productId,
                sizeId,
                quantity
        );

        cartDAO.addItemToCart(cartItem);
    }

    private void updateCartItem(HttpServletRequest request) throws SQLException {
        int cartItemId = Integer.parseInt(request.getParameter("cartItemId"));
        int quantity = Integer.parseInt(request.getParameter("quantity"));

        if (quantity <= 0) {
            cartDAO.removeCartItem(cartItemId);
        } else {
            cartDAO.updateCartItemQuantity(cartItemId, quantity);
        }
    }

    private void removeCartItem(HttpServletRequest request) throws SQLException {
        int cartItemId = Integer.parseInt(request.getParameter("cartItemId"));
        cartDAO.removeCartItem(cartItemId);
    }

    private Cart getOrCreateCart(int userId) throws SQLException {
        Cart cart = cartDAO.getCartByUserId(userId);

        if (cart == null) {
            int cartId = cartDAO.createCart(userId);
            cart = new Cart(cartId, userId, null);
        }

        return cart;
    }
}
