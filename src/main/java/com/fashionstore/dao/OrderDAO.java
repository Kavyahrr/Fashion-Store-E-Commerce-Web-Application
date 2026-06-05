package com.fashionstore.dao;

import java.sql.SQLException;
import java.util.List;

import com.fashionstore.model.Order;
import com.fashionstore.model.OrderItem;
import com.fashionstore.model.OrderItemDetails;

public interface OrderDAO {

    int createOrder(Order order) throws SQLException;

    boolean addOrderItem(OrderItem orderItem) throws SQLException;

    List<Order> getOrdersByUserId(int userId) throws SQLException;

    Order getOrderById(int orderId) throws SQLException;

    List<OrderItem> getOrderItemsByOrderId(int orderId) throws SQLException;

    List<OrderItemDetails> getOrderItemDetailsByOrderId(int orderId) throws SQLException;

    boolean updateOrderStatus(int orderId, String orderStatus) throws SQLException;
}
