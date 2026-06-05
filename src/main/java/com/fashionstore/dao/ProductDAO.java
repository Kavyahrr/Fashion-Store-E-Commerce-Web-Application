package com.fashionstore.dao;

import java.math.BigDecimal;
import java.sql.SQLException;
import java.util.List;

import com.fashionstore.model.Product;

public interface ProductDAO {

    List<Product> getAllProducts() throws SQLException;

    Product getProductById(int productId) throws SQLException;

    List<Product> getProductsByCategory(int categoryId) throws SQLException;

    List<Product> searchProducts(String keyword) throws SQLException;

    List<Product> filterProducts(Integer categoryId, String size, BigDecimal minPrice,
                                 BigDecimal maxPrice, String sortBy) throws SQLException;

    List<Product> getLatestProducts(int limit) throws SQLException;

    List<Product> getProductsByPriceRange(BigDecimal minPrice, BigDecimal maxPrice) throws SQLException;

    boolean reduceProductStock(int productId, int quantity) throws SQLException;
}
