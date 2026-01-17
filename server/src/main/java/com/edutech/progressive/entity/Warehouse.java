package com.edutech.progressive.entity;

import java.util.Comparator;
import java.util.Objects;

public class Warehouse implements Comparable<Warehouse> {
    private int warehouseId;
    private int supplierId;
    private String warehouseName;
    private String location;
    private int capacity;

    public Warehouse() { }

    public Warehouse(int warehouseId, int supplierId, String warehouseName, String location, int capacity) {
        this.warehouseId = warehouseId;
        this.supplierId = supplierId;
        this.warehouseName = warehouseName;
        this.location = location;
        this.capacity = capacity;
    }

    public int getWarehouseId() { return warehouseId; }
    public void setWarehouseId(int warehouseId) { this.warehouseId = warehouseId; }

    public int getSupplierId() { return supplierId; }
    public void setSupplierId(int supplierId) { this.supplierId = supplierId; }

    public String getWarehouseName() { return warehouseName; }
    public void setWarehouseName(String warehouseName) { this.warehouseName = warehouseName; }

    public String getLocation() { return location; }
    public void setLocation(String location) { this.location = location; }

    public int getCapacity() { return capacity; }
    public void setCapacity(int capacity) { this.capacity = capacity; }

   
    @Override
    public int compareTo(Warehouse other) {
        if (other == null) return -1;
        int byCapacity = Integer.compare(other.capacity, this.capacity); // desc
        if (byCapacity != 0) return byCapacity;
        String a = this.warehouseName == null ? "" : this.warehouseName;
        String b = other.warehouseName == null ? "" : other.warehouseName;
        return a.compareToIgnoreCase(b);
    }

    
    public static final Comparator<Warehouse> BY_CAPACITY_DESC =
            Comparator.comparingInt(Warehouse::getCapacity).reversed()
                      .thenComparing(Warehouse::getWarehouseName, String.CASE_INSENSITIVE_ORDER);

    @Override
    public String toString() {
        return "Warehouse{" +
                "warehouseId=" + warehouseId +
                ", supplierId=" + supplierId +
                ", warehouseName='" + warehouseName + '\'' +
                ", location='" + location + '\'' +
                ", capacity=" + capacity +
                '}';
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Warehouse)) return false;
        Warehouse warehouse = (Warehouse) o;
        return warehouseId == warehouse.warehouseId;
    }

    @Override
    public int hashCode() {
        return Objects.hash(warehouseId);
    }
}
