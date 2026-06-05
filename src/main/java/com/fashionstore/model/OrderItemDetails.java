package com.fashionstore.model;

import java.math.BigDecimal;

public class OrderItemDetails {

    private int orderItemId;
    private int orderId;
    private int productId;
    private int sizeId;
    private String productName;
    private String imageUrl;
    private String size;
    private int quantity;
    private BigDecimal price;
    private BigDecimal itemTotal;

    public OrderItemDetails() {
    }

    public OrderItemDetails(int orderItemId, int orderId, int productId, int sizeId,
                            String productName, String imageUrl, String size,
                            int quantity, BigDecimal price, BigDecimal itemTotal) {
        this.orderItemId = orderItemId;
        this.orderId = orderId;
        this.productId = productId;
        this.sizeId = sizeId;
        this.productName = productName;
        this.imageUrl = imageUrl;
        this.size = size;
        this.quantity = quantity;
        this.price = price;
        this.itemTotal = itemTotal;
    }

    public int getOrderItemId() {
        return orderItemId;
    }

    public void setOrderItemId(int orderItemId) {
        this.orderItemId = orderItemId;
    }

    public int getOrderId() {
        return orderId;
    }

    public void setOrderId(int orderId) {
        this.orderId = orderId;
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

    public int getQuantity() {
        return quantity;
    }

    public void setQuantity(int quantity) {
        this.quantity = quantity;
    }


    public BigDecimal getPrice() {
        return price;
    }

    public void setPrice(BigDecimal price) {
        this.price = price;
    }

    public BigDecimal getItemTotal() {
        return itemTotal;
    }

    public void setItemTotal(BigDecimal itemTotal) {
        this.itemTotal = itemTotal;
    }
}
