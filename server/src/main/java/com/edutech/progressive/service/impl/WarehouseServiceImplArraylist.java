package com.edutech.progressive.service.impl;


import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;
//newly added
import com.edutech.progressive.entity.Warehouse;
import com.edutech.progressive.service.WarehouseService;

public class WarehouseServiceImplArraylist implements WarehouseService {

    private final List<Warehouse> warehouses = new ArrayList<>();

    @Override
    public List<Warehouse> getAllWarehouses() {
        return new ArrayList<>(warehouses);
    }

    @Override
    public int addWarehouse(Warehouse warehouse) {
        warehouses.add(warehouse);
        return warehouses.size();
    }

     public List<Warehouse> getWarehousesSortedByCapacity() {
        List<Warehouse> sortedWarehouses = warehouses;
        sortedWarehouses.sort(Comparator.comparing(Warehouse::getCapacity)); // Sort by supplier name
        return sortedWarehouses;
    }

    @Override
    public void emptyArrayList() {
        warehouses.clear();
    }

    @Override
    public void updateWarehouse(Warehouse warehouse) {
        for (int i = 0; i < warehouses.size(); i++) {
            if (warehouses.get(i).getWarehouseId() == warehouse.getWarehouseId()) {
                warehouses.set(i, warehouse);
                return;
            }
        }
    }

    @Override
    public void deleteWarehouse(int warehouseId) {
        warehouses.removeIf(w -> w.getWarehouseId() == warehouseId);
    }

    @Override
    public Warehouse getWarehouseById(int warehouseId) {
        return warehouses.stream().filter(w -> w.getWarehouseId() == warehouseId).findFirst().orElse(null);
    }

    @Override
    public List<Warehouse> getWarehouseBySupplier(int supplierId) {
        List<Warehouse> result = new ArrayList<>();
        for (Warehouse w : warehouses) {
            if (w.getSupplierId() == supplierId) result.add(w);
        }
        return result;
    }
}
