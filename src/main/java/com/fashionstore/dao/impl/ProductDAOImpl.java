package com.fashionstore.dao.impl;

import java.math.BigDecimal;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import com.fashionstore.dao.ProductDAO;
import com.fashionstore.model.Product;
import com.fashionstore.util.DBConnection;

public class ProductDAOImpl implements ProductDAO {

    @Override
    public List<Product> getAllProducts() throws SQLException {
        String sql = "SELECT * FROM products ORDER BY created_at DESC";
        List<Product> products = new ArrayList<>();

        try (Connection connection = DBConnection.getConnection();
             PreparedStatement ps = connection.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                products.add(mapProduct(rs));
            }
        }

        return products;
    }

    @Override
    public Product getProductById(int productId) throws SQLException {
        String sql = "SELECT * FROM products WHERE product_id = ?";

        try (Connection connection = DBConnection.getConnection();
             PreparedStatement ps = connection.prepareStatement(sql)) {

            ps.setInt(1, productId);

            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    return mapProduct(rs);
                }
            }
        }

        return null;
    }

    @Override
    public List<Product> getProductsByCategory(int categoryId) throws SQLException {
        String sql =
                "SELECT * FROM products " +
                "WHERE " + getCategoryCondition(categoryId, false) +
                " ORDER BY created_at DESC";

        List<Product> products = new ArrayList<>();

        try (Connection connection = DBConnection.getConnection();
             PreparedStatement ps = connection.prepareStatement(sql)) {

            setCategoryParams(ps, categoryId, 1);

            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    products.add(mapProduct(rs));
                }
            }
        }

        return products;
    }

    @Override
    public List<Product> searchProducts(String keyword) throws SQLException {
        String sql = "SELECT * FROM products WHERE product_name LIKE ? OR description LIKE ? ORDER BY created_at DESC";
        List<Product> products = new ArrayList<>();

        try (Connection connection = DBConnection.getConnection();
             PreparedStatement ps = connection.prepareStatement(sql)) {

            String searchKeyword = "%" + keyword + "%";
            ps.setString(1, searchKeyword);
            ps.setString(2, searchKeyword);

            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    products.add(mapProduct(rs));
                }
            }
        }

        return products;
    }

    @Override
    public List<Product> filterProducts(Integer categoryId, String size, BigDecimal minPrice,
                                        BigDecimal maxPrice, String sortBy) throws SQLException {

        StringBuilder sql = new StringBuilder(
                "SELECT DISTINCT p.* FROM products p " +
                "LEFT JOIN product_sizes ps ON p.product_id = ps.product_id " +
                "WHERE 1=1"
        );

        List<Object> params = new ArrayList<>();

        if (categoryId != null) {
            sql.append(" AND (").append(getCategoryCondition(categoryId, true)).append(")");
            addCategoryParams(params, categoryId);
        }

        if (size != null && !size.trim().isEmpty()) {
            sql.append(" AND ps.size = ?");
            params.add(size);
        }

        if (minPrice != null) {
            sql.append(" AND p.price >= ?");
            params.add(minPrice);
        }

        if (maxPrice != null) {
            sql.append(" AND p.price <= ?");
            params.add(maxPrice);
        }

        if ("price_low_high".equals(sortBy)) {
            sql.append(" ORDER BY p.price ASC");
        } else if ("price_high_low".equals(sortBy)) {
            sql.append(" ORDER BY p.price DESC");
        } else if ("name_asc".equals(sortBy)) {
            sql.append(" ORDER BY p.product_name ASC");
        } else if ("name_desc".equals(sortBy)) {
            sql.append(" ORDER BY p.product_name DESC");
        } else {
            sql.append(" ORDER BY p.created_at DESC");
        }

        List<Product> products = new ArrayList<>();

        try (Connection connection = DBConnection.getConnection();
             PreparedStatement ps = connection.prepareStatement(sql.toString())) {

            for (int i = 0; i < params.size(); i++) {
                ps.setObject(i + 1, params.get(i));
            }

            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    products.add(mapProduct(rs));
                }
            }
        }

        return products;
    }

    @Override
    public List<Product> getLatestProducts(int limit) throws SQLException {
        String sql = "SELECT * FROM products ORDER BY created_at DESC LIMIT ?";
        List<Product> products = new ArrayList<>();

        try (Connection connection = DBConnection.getConnection();
             PreparedStatement ps = connection.prepareStatement(sql)) {

            ps.setInt(1, limit);

            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    products.add(mapProduct(rs));
                }
            }
        }

        return products;
    }

    @Override
    public List<Product> getProductsByPriceRange(BigDecimal minPrice, BigDecimal maxPrice) throws SQLException {
        String sql = "SELECT * FROM products WHERE price BETWEEN ? AND ? ORDER BY price ASC";
        List<Product> products = new ArrayList<>();

        try (Connection connection = DBConnection.getConnection();
             PreparedStatement ps = connection.prepareStatement(sql)) {

            ps.setBigDecimal(1, minPrice);
            ps.setBigDecimal(2, maxPrice);

            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    products.add(mapProduct(rs));
                }
            }
        }

        return products;
    }

    @Override
    public boolean reduceProductStock(int productId, int quantity) throws SQLException {
        String sql = "UPDATE products SET stock_quantity = stock_quantity - ? " +
                     "WHERE product_id = ? AND stock_quantity >= ?";

        try (Connection connection = DBConnection.getConnection();
             PreparedStatement ps = connection.prepareStatement(sql)) {

            ps.setInt(1, quantity);
            ps.setInt(2, productId);
            ps.setInt(3, quantity);

            return ps.executeUpdate() > 0;
        }
    }

    private String getCategoryCondition(int categoryId, boolean useAlias) {
        String prefix = useAlias ? "p." : "";

        if (categoryId == 1) {
            return prefix + "category_id = ? OR " + prefix + "product_name LIKE ?";
        } else if (categoryId == 2) {
            return prefix + "category_id = ? OR " + prefix + "product_name LIKE ?";
        } else if (categoryId == 3) {
            return prefix + "category_id = ? OR " + prefix + "product_name LIKE ?";
        } else {
            return prefix + "category_id = ?";
        }
    }

    private void setCategoryParams(PreparedStatement ps, int categoryId, int startIndex) throws SQLException {
        ps.setInt(startIndex, categoryId);

        if (categoryId == 1) {
            ps.setString(startIndex + 1, "Men %");
        } else if (categoryId == 2) {
            ps.setString(startIndex + 1, "Women %");
        } else if (categoryId == 3) {
            ps.setString(startIndex + 1, "Kids %");
        }
    }

    private void addCategoryParams(List<Object> params, int categoryId) {
        params.add(categoryId);

        if (categoryId == 1) {
            params.add("Men %");
        } else if (categoryId == 2) {
            params.add("Women %");
        } else if (categoryId == 3) {
            params.add("Kids %");
        }
    }

    private Product mapProduct(ResultSet rs) throws SQLException {
        return new Product(
                rs.getInt("product_id"),
                rs.getInt("category_id"),
                rs.getString("product_name"),
                rs.getString("description"),
                rs.getBigDecimal("price"),
                rs.getString("image_url"),
                rs.getInt("stock_quantity"),
                rs.getTimestamp("created_at")
        );
    }
}
