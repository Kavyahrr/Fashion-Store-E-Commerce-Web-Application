package com.fashionstore.controller;

import java.io.IOException;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

@WebServlet("/order-success")
public class OrderSuccessServlet extends HttpServlet {
    private static final long serialVersionUID = 1L;

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        HttpSession session = request.getSession(false);

        if (session == null || session.getAttribute("loggedInUser") == null) {
            response.sendRedirect(request.getContextPath() + "/login");
            return;
        }

        Object lastOrderId = session.getAttribute("lastOrderId");

        if (lastOrderId == null) {
            response.sendRedirect(request.getContextPath() + "/orders");
            return;
        }

        request.setAttribute("orderId", lastOrderId);
        request.setAttribute("pageCss", "checkout.css");

        request.getRequestDispatcher("/WEB-INF/views/order-success.jsp").forward(request, response);
    }
}
