package com.edutech.progressive.dao;


import java.sql.*;
import java.util.ArrayList;
import java.util.List;

import com.edutech.progressive.config.DatabaseConnectionManager;
import com.edutech.progressive.entity.Warehouse;

public class WarehouseDAOImpl implements WarehouseDAO {

    @Override
    public int addWarehouse(Warehouse warehouse) {
        String sql = "INSERT INTO Warehouse (supplier_id, warehouse_name, location, capacity) VALUES (?, ?, ?, ?)";
        try (Connection conn = DatabaseConnectionManager.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {

            ps.setInt(1, warehouse.getSupplierId());
            ps.setString(2, warehouse.getWarehouseName());
            ps.setString(3, warehouse.getLocation());
            ps.setInt(4, warehouse.getCapacity());

            int rows = ps.executeUpdate();
            if (rows > 0) {
                try (ResultSet rs = ps.getGeneratedKeys()) {
                    if (rs.next()) return rs.getInt(1);
                }
            }
            return rows;
        } catch (SQLException e) {
            throw new RuntimeException("Error adding warehouse", e);
        }
    }

    @Override
    public Warehouse getWarehouseById(int warehouseId) {
        String sql = "SELECT warehouse_id, supplier_id, warehouse_name, location, capacity FROM Warehouse WHERE warehouse_id=?";
        try (Connection conn = DatabaseConnectionManager.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, warehouseId);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    Warehouse w = new Warehouse();
                    w.setWarehouseId(rs.getInt("warehouse_id"));
                    w.setSupplierId(rs.getInt("supplier_id"));
                    w.setWarehouseName(rs.getString("warehouse_name"));
                    w.setLocation(rs.getString("location"));
                    w.setCapacity(rs.getInt("capacity"));
                    return w;
                }
                return null;
            }
        } catch (SQLException e) {
            throw new RuntimeException("Error fetching warehouse by id", e);
        }
    }

    @Override
    public void updateWarehouse(Warehouse warehouse) {
        String sql = "UPDATE Warehouse SET supplier_id=?, warehouse_name=?, location=?, capacity=? WHERE warehouse_id=?";
        try (Connection conn = DatabaseConnectionManager.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, warehouse.getSupplierId());
            ps.setString(2, warehouse.getWarehouseName());
            ps.setString(3, warehouse.getLocation());
            ps.setInt(4, warehouse.getCapacity());
            ps.setInt(5, warehouse.getWarehouseId());
            ps.executeUpdate();
        } catch (SQLException e) {
            throw new RuntimeException("Error updating warehouse", e);
        }
    }

    @Override
    public void deleteWarehouse(int warehouseId) {
        String sql = "DELETE FROM Warehouse WHERE warehouse_id=?";
        try (Connection conn = DatabaseConnectionManager.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, warehouseId);
            ps.executeUpdate();
        } catch (SQLException e) {
            throw new RuntimeException("Error deleting warehouse", e);
        }
    }

    @Override
    public List<Warehouse> getAllWarehouse() {
        String sql = "SELECT warehouse_id, supplier_id, warehouse_name, location, capacity FROM Warehouse";
        List<Warehouse> list = new ArrayList<>();
        try (Connection conn = DatabaseConnectionManager.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                Warehouse w = new Warehouse();
                w.setWarehouseId(rs.getInt("warehouse_id"));
                w.setSupplierId(rs.getInt("supplier_id"));
                w.setWarehouseName(rs.getString("warehouse_name"));
                w.setLocation(rs.getString("location"));
                w.setCapacity(rs.getInt("capacity"));
                list.add(w);
            }
        } catch (SQLException e) {
            throw new RuntimeException("Error fetching all warehouses", e);
        }
        return list;
    }

    @Override
    public List<Warehouse> getWarehouseBySupplier(int supplierId) {
        String sql = "SELECT warehouse_id, supplier_id, warehouse_name, location, capacity FROM Warehouse WHERE supplier_id=?";
        List<Warehouse> list = new ArrayList<>();
        try (Connection conn = DatabaseConnectionManager.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, supplierId);
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    Warehouse w = new Warehouse();
                    w.setWarehouseId(rs.getInt("warehouse_id"));
                    w.setSupplierId(rs.getInt("supplier_id"));
                    w.setWarehouseName(rs.getString("warehouse_name"));
                    w.setLocation(rs.getString("location"));
                    w.setCapacity(rs.getInt("capacity"));
                    list.add(w);
                }
            }
        } catch (SQLException e) {
            throw new RuntimeException("Error fetching warehouses by supplier", e);
        }
        return list;
    }

    @Override
    public List<Warehouse> getWarehousesSortedByCapacity() {
        List<Warehouse> list = getAllWarehouse();
        list.sort(Warehouse.BY_CAPACITY_DESC);
        return list;
    }
}
