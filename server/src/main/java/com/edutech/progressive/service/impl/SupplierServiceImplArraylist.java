package com.edutech.progressive.service.impl;


import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

import com.edutech.progressive.entity.Supplier;
import com.edutech.progressive.service.SupplierService;

public class SupplierServiceImplArraylist implements SupplierService {

    private final List<Supplier> suppliers = new ArrayList<>();

    @Override
    public List<Supplier> getAllSuppliers() {
        return new ArrayList<>(suppliers);
    }

    @Override
    public int addSupplier(Supplier supplier) {
        suppliers.add(supplier);
        return suppliers.size();
    }

    @Override
    public List<Supplier> getAllSuppliersSortedByName() {
        List<Supplier> copy = new ArrayList<>(suppliers);
        Collections.sort(copy); // uses Comparable (by name)
        return copy;
    }

    @Override
    public void emptyArrayList() {
        suppliers.clear();
    }

    // The following are no-ops in ArrayList version or can be implemented if needed
    @Override
    public void updateSupplier(Supplier supplier) {
        // For demo only: find by id & replace
        for (int i = 0; i < suppliers.size(); i++) {
            if (suppliers.get(i).getSupplierId() == supplier.getSupplierId()) {
                suppliers.set(i, supplier);
                return;
            }
        }
    }

       @Override
    public void deleteSupplier(int supplierId) {
        suppliers.removeIf(s -> s.getSupplierId() == supplierId);
    }

    @Override
    public Supplier getSupplierById(int supplierId) {
        return suppliers.stream().filter(s -> s.getSupplierId() == supplierId).findFirst().orElse(null);
    }
}