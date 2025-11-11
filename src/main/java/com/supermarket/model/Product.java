package com.supermarket.model;

public class Product {
    private String id;
    private String name;
    private String type;          // category
    private String unit;          // chiếc, hộp...
    private int stockQuantity;
    private double unitPrice;

    public Product() {}

    public Product(String id, String name, String type, String unit, int stockQuantity, double unitPrice) {
        this.id = id;
        this.name = name;
        this.type = type;
        this.unit = unit;
        this.stockQuantity = stockQuantity;
        this.unitPrice = unitPrice;
    }

    // Getters & Setters
    public String getId() { return id; }
    public void setId(String id) { this.id = id; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public String getType() { return type; }
    public void setType(String type) { this.type = type; }

    public String getUnit() { return unit; }
    public void setUnit(String unit) { this.unit = unit; }

    public int getStockQuantity() { return stockQuantity; }
    public void setStockQuantity(int stockQuantity) { this.stockQuantity = stockQuantity; }

    public double getUnitPrice() { return unitPrice; }
    public void setUnitPrice(double unitPrice) { this.unitPrice = unitPrice; }

    // ✅ Rất quan trọng: giúp Map<Product,Integer> hoạt động đúng
    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Product)) return false;
        Product other = (Product) o;
        return id != null && id.equals(other.id);
    }

    @Override
    public int hashCode() {
        return id != null ? id.hashCode() : 0;
    }
}
