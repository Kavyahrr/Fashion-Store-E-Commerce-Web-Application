package com.fashionstore.controller;

import java.io.IOException;
import java.io.PrintWriter;
import java.sql.Connection;

import com.fashionstore.util.DBConnection;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet("/db-test")
public class DBTestServlet extends HttpServlet {
    private static final long serialVersionUID = 1L;

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        response.setContentType("text/html");

        try (Connection connection = DBConnection.getConnection();
             PrintWriter out = response.getWriter()) {

            if (connection != null) {
                out.println("<h2>Database connection successful!</h2>");
            } else {
                out.println("<h2>Database connection failed!</h2>");
            }

        } catch (Exception e) {
            response.getWriter().println("<h2>Database connection error!</h2>");
            response.getWriter().println("<pre>");
            e.printStackTrace(response.getWriter());
            response.getWriter().println("</pre>");
        }
    }
}
