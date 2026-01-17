package com.edutech.progressive.dao;

import java.sql.*;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

import com.edutech.progressive.config.DatabaseConnectionManager;
import com.edutech.progressive.entity.Supplier;

public class SupplierDAOImpl implements SupplierDAO {

    @Override
    public int addSupplier(Supplier supplier) {
        String sql = "INSERT INTO Supplier (supplier_name, username, password, contact_email, contact_phone, address, role) "
                +
                "VALUES (?, ?, ?, ?, ?, ?, ?)";
        try (Connection conn = DatabaseConnectionManager.getConnection();
                PreparedStatement ps = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {

            ps.setString(1, supplier.getSupplierName());
            ps.setString(2, supplier.getUsername());
            ps.setString(3, supplier.getPassword());
            ps.setString(4, supplier.getEmail());
            ps.setString(5, supplier.getPhone());
            ps.setString(6, supplier.getAddress());
            ps.setString(7, supplier.getRole()); // may be null

            int rows = ps.executeUpdate();
            if (rows > 0) {
                try (ResultSet rs = ps.getGeneratedKeys()) {
                    if (rs.next())
                        return rs.getInt(1);
                }
            }
            return rows;
        } catch (SQLException e) {
            throw new RuntimeException("Error adding supplier", e);
        }
    }

    @Override
    public Supplier getSupplierById(int supplierId) {
        String sql = "SELECT supplier_id, supplier_name, username, password, contact_email, contact_phone, address, role "
                +
                "FROM Supplier WHERE supplier_id = ?";
        try (Connection conn = DatabaseConnectionManager.getConnection();
                PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, supplierId);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    Supplier s = new Supplier();
                    s.setSupplierId(rs.getInt("supplier_id"));
                    s.setSupplierName(rs.getString("supplier_name"));
                    s.setUsername(rs.getString("username"));
                    s.setPassword(rs.getString("password"));
                    s.setEmail(rs.getString("contact_email"));
                    s.setPhone(rs.getString("contact_phone"));
                    s.setAddress(rs.getString("address"));
                    s.setRole(rs.getString("role"));
                    return s;
                }
                return null;
            }
        } catch (SQLException e) {
            throw new RuntimeException("Error fetching supplier by id", e);
        }
    }

    @Override
    public void updateSupplier(Supplier supplier) {
        String sql = "UPDATE Supplier SET supplier_name=?, username=?, password=?, contact_email=?, contact_phone=?, address=?, role=? "
                +
                "WHERE supplier_id=?";
        try (Connection conn = DatabaseConnectionManager.getConnection();
                PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, supplier.getSupplierName());
            ps.setString(2, supplier.getUsername());
            ps.setString(3, supplier.getPassword());
            ps.setString(4, supplier.getEmail());
            ps.setString(5, supplier.getPhone());
            ps.setString(6, supplier.getAddress());
            ps.setString(7, supplier.getRole());
            ps.setInt(8, supplier.getSupplierId());
            ps.executeUpdate();
        } catch (SQLException e) {
            throw new RuntimeException("Error updating supplier", e);
        }
    }

    @Override
    public void deleteSupplier(int supplierId) {
        String sql = "DELETE FROM Supplier WHERE supplier_id=?";
        try (Connection conn = DatabaseConnectionManager.getConnection();
                PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, supplierId);
            ps.executeUpdate();
        } catch (SQLException e) {
            throw new RuntimeException("Error deleting supplier", e);
        }
    }

    @Override
    public List<Supplier> getAllSuppliers() {
        String sql = "SELECT supplier_id, supplier_name, username, password, contact_email, contact_phone, address, role FROM Supplier";
        List<Supplier> list = new ArrayList<>();
        try (Connection conn = DatabaseConnectionManager.getConnection();
                PreparedStatement ps = conn.prepareStatement(sql);
                ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                Supplier s = new Supplier();
                s.setSupplierId(rs.getInt("supplier_id"));
                s.setSupplierName(rs.getString("supplier_name"));
                s.setUsername(rs.getString("username"));
                s.setPassword(rs.getString("password"));
                s.setEmail(rs.getString("contact_email"));
                s.setPhone(rs.getString("contact_phone"));
                s.setAddress(rs.getString("address"));
                s.setRole(rs.getString("role"));
                list.add(s);
            }
        } catch (SQLException e) {
            throw new RuntimeException("Error fetching all suppliers", e);
        }
        return list;
    }

    @Override
    public List<Supplier> getAllSuppliersSortedByName() {
        List<Supplier> list = getAllSuppliers();
        list.sort(Comparator.comparing(Supplier::getSupplierName, String.CASE_INSENSITIVE_ORDER));
        return list;
    }
}
