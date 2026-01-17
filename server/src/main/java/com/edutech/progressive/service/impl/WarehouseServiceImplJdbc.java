package com.edutech.progressive.service.impl;

import java.util.List;

import com.edutech.progressive.dao.WarehouseDAO;
import com.edutech.progressive.entity.Warehouse;
import com.edutech.progressive.service.WarehouseService;

import java.util.List;

public class WarehouseServiceImplJdbc implements WarehouseService {

    private final WarehouseDAO warehouseDAO;

    public WarehouseServiceImplJdbc(WarehouseDAO warehouseDAO) {
        this.warehouseDAO = warehouseDAO;
    }

    @Override
    public List<Warehouse> getAllWarehouses() {
        return warehouseDAO.getAllWarehouse();
    }

    @Override
    public int addWarehouse(Warehouse warehouse) {
        return warehouseDAO.addWarehouse(warehouse);
    }

    @Override
    public List<Warehouse> getWarehousesSortedByCapacity() {
        return warehouseDAO.getWarehousesSortedByCapacity();
    }

    @Override
    public void updateWarehouse(Warehouse warehouse) {
        warehouseDAO.updateWarehouse(warehouse);
    }

    @Override
    public void deleteWarehouse(int warehouseId) {
        warehouseDAO.deleteWarehouse(warehouseId);
    }

    @Override
    public Warehouse getWarehouseById(int warehouseId) {
        return warehouseDAO.getWarehouseById(warehouseId);
    }

    @Override
    public List<Warehouse> getWarehouseBySupplier(int supplierId) {
        return warehouseDAO.getWarehouseBySupplier(supplierId);
    }

    @Override
    public void emptyArrayList() {
        // Not applicable for JDBC
    }
}
