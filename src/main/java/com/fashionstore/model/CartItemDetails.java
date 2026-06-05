package com.fashionstore.model;

import java.math.BigDecimal;

public class CartItemDetails {

    private int cartItemId;
    private int cartId;
    private int productId;
    private int sizeId;
    private String productName;
    private String imageUrl;
    private String size;
    private BigDecimal price;
    private int quantity;
    private BigDecimal itemTotal;

    public CartItemDetails() {
    }

    public CartItemDetails(int cartItemId, int cartId, int productId, int sizeId,
                           String productName, String imageUrl, String size,
                           BigDecimal price, int quantity, BigDecimal itemTotal) {
        this.cartItemId = cartItemId;
        this.cartId = cartId;
        this.productId = productId;
        this.sizeId = sizeId;
        this.productName = productName;
        this.imageUrl = imageUrl;
        this.size = size;
        this.price = price;
        this.quantity = quantity;
        this.itemTotal = itemTotal;
    }

    public int getCartItemId() {
        return cartItemId;
    }

    public void setCartItemId(int cartItemId) {
        this.cartItemId = cartItemId;
    }

    public int getCartId() {
        return cartId;
    }

    public void setCartId(int cartId) {
        this.cartId = cartId;
    }

    public int getProductId() {
        return productId;
    }

    public void setProductId(int productId) {
        this.productId = productId;
    }

    public int getSizeId() {
        return sizeId;
    }

    public void setSizeId(int sizeId) {
        this.sizeId = sizeId;
    }

    public String getProductName() {
        return productName;
    }

    public void setProductName(String productName) {
        this.productName = productName;
    }

    public String getImageUrl() {
        return imageUrl;
    }

    public void setImageUrl(String imageUrl) {
        this.imageUrl = imageUrl;
    }

    public String getSize() {
        return size;
    }

    public void setSize(String size) {
        this.size = size;
    }

    public BigDecimal getPrice() {
        return price;
    }

    public void setPrice(BigDecimal price) {
        this.price = price;
    }

    public int getQuantity() {
        return quantity;
    }

    public void setQuantity(int quantity) {
        this.quantity = quantity;
    }


    public BigDecimal getItemTotal() {
        return itemTotal;
    }

    public void setItemTotal(BigDecimal itemTotal) {
        this.itemTotal = itemTotal;
    }
}
