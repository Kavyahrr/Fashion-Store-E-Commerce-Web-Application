package com.fashionstore.dao;

import java.sql.SQLException;
import java.util.List;

import com.fashionstore.model.Category;

public interface CategoryDAO {

    List<Category> getAllCategories() throws SQLException;

    Category getCategoryById(int categoryId) throws SQLException;

    Category getCategoryByName(String categoryName) throws SQLException;
}
