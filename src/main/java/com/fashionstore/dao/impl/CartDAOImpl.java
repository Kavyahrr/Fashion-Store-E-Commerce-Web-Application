package com.fashionstore.dao.impl;

import java.math.BigDecimal;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import com.fashionstore.dao.CartDAO;
import com.fashionstore.model.Cart;
import com.fashionstore.model.CartItem;
import com.fashionstore.model.CartItemDetails;
import com.fashionstore.util.DBConnection;
import com.fashionstore.dao.impl.CartDAOImpl;
import com.fashionstore.dao.impl.ProductSizeDAOImpl;

public class CartDAOImpl implements CartDAO {

    @Override
    public Cart getCartByUserId(int userId) throws SQLException {
        String sql = "SELECT * FROM cart WHERE user_id = ?";

        try (Connection connection = DBConnection.getConnection();
             PreparedStatement ps = connection.prepareStatement(sql)) {

            ps.setInt(1, userId);

            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    return mapCart(rs);
                }
            }
        }

        return null;
    }

    @Override
    public int createCart(int userId) throws SQLException {
        String sql = "INSERT INTO cart (user_id) VALUES (?)";

        try (Connection connection = DBConnection.getConnection();
             PreparedStatement ps = connection.prepareStatement(sql, PreparedStatement.RETURN_GENERATED_KEYS)) {

            ps.setInt(1, userId);
            ps.executeUpdate();

            try (ResultSet rs = ps.getGeneratedKeys()) {
                if (rs.next()) {
                    return rs.getInt(1);
                }
            }
        }

        return 0;
    }

    @Override
    public boolean addItemToCart(CartItem cartItem) throws SQLException {
        CartItem existingItem = getCartItem(
                cartItem.getCartId(),
                cartItem.getProductId(),
                cartItem.getSizeId()
        );

        if (existingItem != null) {
            int newQuantity = existingItem.getQuantity() + cartItem.getQuantity();
            return updateCartItemQuantity(existingItem.getCartItemId(), newQuantity);
        }

        String sql = "INSERT INTO cart_items (cart_id, product_id, size_id, quantity) VALUES (?, ?, ?, ?)";

        try (Connection connection = DBConnection.getConnection();
             PreparedStatement ps = connection.prepareStatement(sql)) {

            ps.setInt(1, cartItem.getCartId());
            ps.setInt(2, cartItem.getProductId());
            ps.setInt(3, cartItem.getSizeId());
            ps.setInt(4, cartItem.getQuantity());

            return ps.executeUpdate() > 0;
        }
    }

    @Override
    public List<CartItem> getCartItems(int cartId) throws SQLException {
        String sql = "SELECT * FROM cart_items WHERE cart_id = ?";
        List<CartItem> cartItems = new ArrayList<>();

        try (Connection connection = DBConnection.getConnection();
             PreparedStatement ps = connection.prepareStatement(sql)) {

            ps.setInt(1, cartId);

            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    cartItems.add(mapCartItem(rs));
                }
            }
        }

        return cartItems;
    }

    @Override
    public List<CartItemDetails> getCartItemDetails(int cartId) throws SQLException {
        String sql = "SELECT ci.cart_item_id, ci.cart_id, ci.product_id, ci.size_id, " +
                     "p.product_name, p.image_url, ps.size, p.price, ci.quantity, " +
                     "(p.price * ci.quantity) AS item_total " +
                     "FROM cart_items ci " +
                     "JOIN products p ON ci.product_id = p.product_id " +
                     "JOIN product_sizes ps ON ci.size_id = ps.size_id " +
                     "WHERE ci.cart_id = ?";

        List<CartItemDetails> cartItemDetails = new ArrayList<>();

        try (Connection connection = DBConnection.getConnection();
             PreparedStatement ps = connection.prepareStatement(sql)) {

            ps.setInt(1, cartId);

            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    cartItemDetails.add(mapCartItemDetails(rs));
                }
            }
        }

        return cartItemDetails;
    }

    @Override
    public BigDecimal getCartTotal(int cartId) throws SQLException {
        String sql = "SELECT COALESCE(SUM(p.price * ci.quantity), 0) AS cart_total " +
                     "FROM cart_items ci " +
                     "JOIN products p ON ci.product_id = p.product_id " +
                     "WHERE ci.cart_id = ?";

        try (Connection connection = DBConnection.getConnection();
             PreparedStatement ps = connection.prepareStatement(sql)) {

            ps.setInt(1, cartId);

            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    return rs.getBigDecimal("cart_total");
                }
            }
        }

        return BigDecimal.ZERO;
    }

    @Override
    public boolean updateCartItemQuantity(int cartItemId, int quantity) throws SQLException {
        String sql = "UPDATE cart_items SET quantity = ? WHERE cart_item_id = ?";

        try (Connection connection = DBConnection.getConnection();
             PreparedStatement ps = connection.prepareStatement(sql)) {

            ps.setInt(1, quantity);
            ps.setInt(2, cartItemId);

            return ps.executeUpdate() > 0;
        }
    }

    @Override
    public boolean removeCartItem(int cartItemId) throws SQLException {
        String sql = "DELETE FROM cart_items WHERE cart_item_id = ?";

        try (Connection connection = DBConnection.getConnection();
             PreparedStatement ps = connection.prepareStatement(sql)) {

            ps.setInt(1, cartItemId);

            return ps.executeUpdate() > 0;
        }
    }

    @Override
    public boolean clearCart(int cartId) throws SQLException {
        String sql = "DELETE FROM cart_items WHERE cart_id = ?";

        try (Connection connection = DBConnection.getConnection();
             PreparedStatement ps = connection.prepareStatement(sql)) {

            ps.setInt(1, cartId);

            return ps.executeUpdate() >= 0;
        }
    }

    @Override
    public CartItem getCartItem(int cartId, int productId, int sizeId) throws SQLException {
        String sql = "SELECT * FROM cart_items WHERE cart_id = ? AND product_id = ? AND size_id = ?";

        try (Connection connection = DBConnection.getConnection();
             PreparedStatement ps = connection.prepareStatement(sql)) {

            ps.setInt(1, cartId);
            ps.setInt(2, productId);
            ps.setInt(3, sizeId);

            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    return mapCartItem(rs);
                }
            }
        }

        return null;
    }

    private Cart mapCart(ResultSet rs) throws SQLException {
        return new Cart(
                rs.getInt("cart_id"),
                rs.getInt("user_id"),
                rs.getTimestamp("created_at")
        );
    }

    private CartItem mapCartItem(ResultSet rs) throws SQLException {
        return new CartItem(
                rs.getInt("cart_item_id"),
                rs.getInt("cart_id"),
                rs.getInt("product_id"),
                rs.getInt("size_id"),
                rs.getInt("quantity")
        );
    }

    private CartItemDetails mapCartItemDetails(ResultSet rs) throws SQLException {
        return new CartItemDetails(
                rs.getInt("cart_item_id"),
                rs.getInt("cart_id"),
                rs.getInt("product_id"),
                rs.getInt("size_id"),
                rs.getString("product_name"),
                rs.getString("image_url"),
                rs.getString("size"),
                rs.getBigDecimal("price"),
                rs.getInt("quantity"),
                rs.getBigDecimal("item_total")
        );
    }
}
