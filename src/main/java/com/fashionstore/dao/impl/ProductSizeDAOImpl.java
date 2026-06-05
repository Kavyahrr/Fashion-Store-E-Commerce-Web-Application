package com.fashionstore.dao.impl;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import com.fashionstore.dao.ProductSizeDAO;
import com.fashionstore.model.ProductSize;
import com.fashionstore.util.DBConnection;

public class ProductSizeDAOImpl implements ProductSizeDAO {

    @Override
    public List<ProductSize> getSizesByProductId(int productId) throws SQLException {
        String sql = "SELECT * FROM product_sizes WHERE product_id = ? ORDER BY size";
        List<ProductSize> sizes = new ArrayList<>();

        try (Connection connection = DBConnection.getConnection();
             PreparedStatement ps = connection.prepareStatement(sql)) {

            ps.setInt(1, productId);

            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    sizes.add(mapProductSize(rs));
                }
            }
        }

        return sizes;
    }

    @Override
    public ProductSize getProductSizeById(int sizeId) throws SQLException {
        String sql = "SELECT * FROM product_sizes WHERE size_id = ?";

        try (Connection connection = DBConnection.getConnection();
             PreparedStatement ps = connection.prepareStatement(sql)) {

            ps.setInt(1, sizeId);

            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    return mapProductSize(rs);
                }
            }
        }

        return null;
    }

    @Override
    public ProductSize getProductSize(int productId, String size) throws SQLException {
        String sql = "SELECT * FROM product_sizes WHERE product_id = ? AND size = ?";

        try (Connection connection = DBConnection.getConnection();
             PreparedStatement ps = connection.prepareStatement(sql)) {

            ps.setInt(1, productId);
            ps.setString(2, size);

            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    return mapProductSize(rs);
                }
            }
        }

        return null;
    }

    @Override
    public boolean isSizeAvailable(int productId, String size, int quantity) throws SQLException {
        String sql = "SELECT stock_quantity FROM product_sizes WHERE product_id = ? AND size = ?";

        try (Connection connection = DBConnection.getConnection();
             PreparedStatement ps = connection.prepareStatement(sql)) {

            ps.setInt(1, productId);
            ps.setString(2, size);

            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    return rs.getInt("stock_quantity") >= quantity;
                }
            }
        }

        return false;
    }

    @Override
    public boolean reduceSizeStock(int sizeId, int quantity) throws SQLException {
        String sql = "UPDATE product_sizes SET stock_quantity = stock_quantity - ? " +
                     "WHERE size_id = ? AND stock_quantity >= ?";

        try (Connection connection = DBConnection.getConnection();
             PreparedStatement ps = connection.prepareStatement(sql)) {

            ps.setInt(1, quantity);
            ps.setInt(2, sizeId);
            ps.setInt(3, quantity);

            return ps.executeUpdate() > 0;
        }
    }

    private ProductSize mapProductSize(ResultSet rs) throws SQLException {
        return new ProductSize(
                rs.getInt("size_id"),
                rs.getInt("product_id"),
                rs.getString("size"),
                rs.getInt("stock_quantity")
        );
    }
}
