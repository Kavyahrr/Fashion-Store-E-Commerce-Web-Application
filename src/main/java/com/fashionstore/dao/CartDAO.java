package com.fashionstore.dao;

import java.math.BigDecimal;
import java.sql.SQLException;
import java.util.List;

import com.fashionstore.model.Cart;
import com.fashionstore.model.CartItem;
import com.fashionstore.model.CartItemDetails;

public interface CartDAO {

    Cart getCartByUserId(int userId) throws SQLException;

    int createCart(int userId) throws SQLException;

    boolean addItemToCart(CartItem cartItem) throws SQLException;

    List<CartItem> getCartItems(int cartId) throws SQLException;

    List<CartItemDetails> getCartItemDetails(int cartId) throws SQLException;

    BigDecimal getCartTotal(int cartId) throws SQLException;

    boolean updateCartItemQuantity(int cartItemId, int quantity) throws SQLException;

    boolean removeCartItem(int cartItemId) throws SQLException;

    boolean clearCart(int cartId) throws SQLException;

    CartItem getCartItem(int cartId, int productId, int sizeId) throws SQLException;
}
