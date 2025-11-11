package com.supermarket.model;

public class OrderProduct {
    private Product product;
    private int quantity;
    private double price;

    public OrderProduct() {}

    public OrderProduct(Product product, int quantity, double price) {
        this.product = product;
        this.quantity = quantity;
        this.price = price;
    }

    public Product getProduct() { return product; }
    public void setProduct(Product product) { this.product = product; }

    public int getQuantity() { return quantity; }
    public void setQuantity(int quantity) { this.quantity = quantity; }

    public double getPrice() { return price; }
    public void setPrice(double price) { this.price = price; }

    // ✅ Tính thành tiền từng dòng sản phẩm
    public double getSubtotal() {
        return quantity * price;
    }
}
