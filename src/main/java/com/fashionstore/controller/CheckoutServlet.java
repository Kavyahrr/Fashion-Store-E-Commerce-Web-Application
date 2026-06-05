package com.fashionstore.controller;

import java.io.IOException;
import java.math.BigDecimal;
import java.sql.SQLException;
import java.util.List;

import com.fashionstore.dao.CartDAO;
import com.fashionstore.dao.OrderDAO;
import com.fashionstore.dao.ProductDAO;
import com.fashionstore.dao.ProductSizeDAO;
import com.fashionstore.dao.impl.CartDAOImpl;
import com.fashionstore.dao.impl.OrderDAOImpl;
import com.fashionstore.dao.impl.ProductDAOImpl;
import com.fashionstore.dao.impl.ProductSizeDAOImpl;
import com.fashionstore.model.Cart;
import com.fashionstore.model.CartItemDetails;
import com.fashionstore.model.Order;
import com.fashionstore.model.OrderItem;
import com.fashionstore.model.User;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

@WebServlet("/checkout")
public class CheckoutServlet extends HttpServlet {
    private static final long serialVersionUID = 1L;

    private CartDAO cartDAO;
    private OrderDAO orderDAO;
    private ProductDAO productDAO;
    private ProductSizeDAO productSizeDAO;

    @Override
    public void init() throws ServletException {
        cartDAO = new CartDAOImpl();
        orderDAO = new OrderDAOImpl();
        productDAO = new ProductDAOImpl();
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
            Cart cart = cartDAO.getCartByUserId(loggedInUser.getUserId());

            if (cart == null) {
                response.sendRedirect(request.getContextPath() + "/cart");
                return;
            }

            List<CartItemDetails> cartItems = cartDAO.getCartItemDetails(cart.getCartId());

            if (cartItems == null || cartItems.isEmpty()) {
                response.sendRedirect(request.getContextPath() + "/cart");
                return;
            }

            BigDecimal cartTotal = cartDAO.getCartTotal(cart.getCartId());

            request.setAttribute("user", loggedInUser);
            request.setAttribute("cartItems", cartItems);
            request.setAttribute("cartTotal", cartTotal);
            request.setAttribute("pageCss", "checkout.css");

            request.getRequestDispatcher("/WEB-INF/views/checkout.jsp").forward(request, response);

        } catch (SQLException e) {
            throw new ServletException("Unable to load checkout page", e);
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

        User loggedInUser = (User) session.getAttribute("loggedInUser");

        String paymentType = request.getParameter("paymentType");
        String paymentMethod = "Cash on Delivery";

        if ("gpay".equals(paymentType)) {
            paymentMethod = "GPay - Dummy Paid";
        } else if ("phonepe".equals(paymentType)) {
            paymentMethod = "PhonePe - Dummy Paid";
        } else if ("paytm".equals(paymentType)) {
            paymentMethod = "Paytm - Dummy Paid";
        } else if ("upi".equals(paymentType)) {
            paymentMethod = "UPI - Dummy Paid";
        } else if ("card".equals(paymentType)) {
            paymentMethod = "Debit/Credit Card - Dummy Paid";

            String cardNumber = request.getParameter("cardNumber");
            String cardName = request.getParameter("cardName");
            String expiry = request.getParameter("expiry");
            String cvv = request.getParameter("cvv");

            if (cardNumber == null || cardNumber.trim().isEmpty()
                    || cardName == null || cardName.trim().isEmpty()
                    || expiry == null || expiry.trim().isEmpty()
                    || cvv == null || cvv.trim().isEmpty()) {
                response.sendRedirect(request.getContextPath() + "/checkout");
                return;
            }
        }

        try {
            Cart cart = cartDAO.getCartByUserId(loggedInUser.getUserId());

            if (cart == null) {
                response.sendRedirect(request.getContextPath() + "/cart");
                return;
            }

            List<CartItemDetails> cartItems = cartDAO.getCartItemDetails(cart.getCartId());

            if (cartItems == null || cartItems.isEmpty()) {
                response.sendRedirect(request.getContextPath() + "/cart");
                return;
            }

            BigDecimal cartTotal = cartDAO.getCartTotal(cart.getCartId());

            Order order = new Order(
                    loggedInUser.getUserId(),
                    cartTotal,
                    paymentMethod,
                    "Pending"
            );

            int orderId = orderDAO.createOrder(order);

            if (orderId <= 0) {
                throw new ServletException("Order could not be created");
            }

            for (CartItemDetails cartItem : cartItems) {
                OrderItem orderItem = new OrderItem(
                        orderId,
                        cartItem.getProductId(),
                        cartItem.getSizeId(),
                        cartItem.getQuantity(),
                        cartItem.getPrice()
                );

                orderDAO.addOrderItem(orderItem);
                productDAO.reduceProductStock(cartItem.getProductId(), cartItem.getQuantity());
                productSizeDAO.reduceSizeStock(cartItem.getSizeId(), cartItem.getQuantity());
            }

            cartDAO.clearCart(cart.getCartId());
            session.setAttribute("lastOrderId", orderId);

            response.sendRedirect(request.getContextPath() + "/order-success");

        } catch (SQLException e) {
            throw new ServletException("Unable to place order", e);
        }
    }
}