package com.edutech.progressive.dao;

import java.sql.SQLException;
import java.util.List;

import com.edutech.progressive.entity.Product;

public interface ProductDAO {
    int addProduct(Product product) throws SQLException;

    Product getProductById(int productId) throws SQLException;

    void updateProduct(Product product) throws SQLException;

    void deleteProduct(int productId) throws SQLException;

    List<Product> getAllProducts() throws SQLException;
}
