package com.fashionstore.dao;

import java.sql.SQLException;
import java.util.List;

import com.fashionstore.model.ProductSize;

public interface ProductSizeDAO {

    List<ProductSize> getSizesByProductId(int productId) throws SQLException;

    ProductSize getProductSizeById(int sizeId) throws SQLException;

    ProductSize getProductSize(int productId, String size) throws SQLException;

    boolean isSizeAvailable(int productId, String size, int quantity) throws SQLException;

    boolean reduceSizeStock(int sizeId, int quantity) throws SQLException;
}
