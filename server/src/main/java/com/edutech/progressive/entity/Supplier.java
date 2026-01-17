package com.edutech.progressive.entity;

import java.util.Comparator;
import java.util.Objects;

public class Supplier implements Comparable<Supplier> {
    private int supplierId;
    private String supplierName;
    private String email;
    private String phone;
    private String address;
    private String username;
    private String password;
    private String role; 

    public Supplier() { }

    public Supplier(int supplierId, String supplierName, String email, String phone,
                    String address, String username, String password, String role) {
        this.supplierId = supplierId;
        this.supplierName = supplierName;
        this.email = email;
        this.phone = phone;
        this.address = address;
        this.username = username;
        this.password = password;
        this.role = role;
    }

    // Getters & Setters
    public int getSupplierId() { return supplierId; }
    public void setSupplierId(int supplierId) { this.supplierId = supplierId; }

    public String getSupplierName() { return supplierName; }
    public void setSupplierName(String supplierName) { this.supplierName = supplierName; }

    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }

    public String getPhone() { return phone; }
    public void setPhone(String phone) { this.phone = phone; }

    public String getAddress() { return address; }
    public void setAddress(String address) { this.address = address; }

    public String getUsername() { return username; }
    public void setUsername(String username) { this.username = username; }

    public String getPassword() { return password; }
    public void setPassword(String password) { this.password = password; }

    public String getRole() { return role; }
    public void setRole(String role) { this.role = role; }


    @Override
    public int compareTo(Supplier other) {
        if (other == null) return 1;
        String a = this.supplierName == null ? "" : this.supplierName;
        String b = other.supplierName == null ? "" : other.supplierName;
        return a.compareToIgnoreCase(b);
    }
    public static final Comparator<Supplier> BY_NAME =
            Comparator.comparing(Supplier::getSupplierName, String.CASE_INSENSITIVE_ORDER);

    @Override
    public String toString() {
        return "Supplier{" +
                "supplierId=" + supplierId +
                ", supplierName='" + supplierName + '\'' +
                ", email='" + email + '\'' +
                ", phone='" + phone + '\'' +
                ", address='" + address + '\'' +
                ", username='" + username + '\'' +
                ", role='" + role + '\'' +
                '}';
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Supplier)) return false;
        Supplier supplier = (Supplier) o;
        return supplierId == supplier.supplierId;
    }

    @Override
    public int hashCode() {
        return Objects.hash(supplierId);
    }
}
