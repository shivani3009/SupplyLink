package com.edutech.progressive.dao;

import java.math.BigDecimal;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

import com.edutech.progressive.config.DatabaseConnectionManager;
import com.edutech.progressive.entity.Product;

public class ProductDAOImpl implements ProductDAO {

    @Override
    public int addProduct(Product product) {
        String sql = "INSERT INTO Product (warehouse_id, product_name, product_description, quantity, price) " +
                     "VALUES (?, ?, ?, ?, ?)";
        try (Connection conn = DatabaseConnectionManager.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {

            ps.setInt(1, product.getWarehouseId());
            ps.setString(2, product.getProductName());
            ps.setString(3, product.getProductDescription());
            ps.setInt(4, product.getQuantity());
            BigDecimal priceDecimal = new BigDecimal(product.getPrice()).movePointLeft(2);
            ps.setBigDecimal(5, priceDecimal);

            int rows = ps.executeUpdate();
            if (rows > 0) {
                try (ResultSet rs = ps.getGeneratedKeys()) {
                    if (rs.next()) return rs.getInt(1);
                }
            }
            return rows; // fallback
        } catch (SQLException e) {
            throw new RuntimeException("Error adding product", e);
        }
    }

    @Override
    public Product getProductById(int productId) {
        String sql = "SELECT product_id, warehouse_id, product_name, product_description, quantity, price " +
                     "FROM Product WHERE product_id = ?";
        try (Connection conn = DatabaseConnectionManager.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, productId);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    Product p = new Product();
                    p.setProductId(rs.getInt("product_id"));
                    p.setWarehouseId(rs.getInt("warehouse_id"));
                    p.setProductName(rs.getString("product_name"));
                    p.setProductDescription(rs.getString("product_description"));
                    p.setQuantity(rs.getInt("quantity"));
                    long cents = rs.getBigDecimal("price").movePointRight(2).longValueExact();
                    p.setPrice(cents);
                    return p;
                }
                return null;
            }
        } catch (SQLException e) {
            throw new RuntimeException("Error fetching product by id", e);
        }
    }

    @Override
    public void updateProduct(Product product) {
        String sql = "UPDATE Product SET warehouse_id=?, product_name=?, product_description=?, quantity=?, price=? " +
                     "WHERE product_id=?";
        try (Connection conn = DatabaseConnectionManager.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, product.getWarehouseId());
            ps.setString(2, product.getProductName());
            ps.setString(3, product.getProductDescription());
            ps.setInt(4, product.getQuantity());
            BigDecimal priceDecimal = new BigDecimal(product.getPrice()).movePointLeft(2);
            ps.setBigDecimal(5, priceDecimal);
            ps.setInt(6, product.getProductId());

            ps.executeUpdate();
        } catch (SQLException e) {
            throw new RuntimeException("Error updating product", e);
        }
    }

    @Override
    public void deleteProduct(int productId) {
        String sql = "DELETE FROM Product WHERE product_id=?";
        try (Connection conn = DatabaseConnectionManager.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, productId);
            ps.executeUpdate();
        } catch (SQLException e) {
            throw new RuntimeException("Error deleting product", e);
        }
    }

    @Override
    public List<Product> getAllProducts() {
        String sql = "SELECT product_id, warehouse_id, product_name, product_description, quantity, price FROM Product";
        List<Product> list = new ArrayList<>();
        try (Connection conn = DatabaseConnectionManager.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                Product p = new Product();
                p.setProductId(rs.getInt("product_id"));
                p.setWarehouseId(rs.getInt("warehouse_id"));
                p.setProductName(rs.getString("product_name"));
                p.setProductDescription(rs.getString("product_description"));
                p.setQuantity(rs.getInt("quantity"));
                long cents = rs.getBigDecimal("price").movePointRight(2).longValueExact();
                p.setPrice(cents);
                list.add(p);
            }
        } catch (SQLException e) {
            throw new RuntimeException("Error fetching all products", e);
        }
        return list;
    }
}

