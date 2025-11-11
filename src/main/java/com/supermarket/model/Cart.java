package com.supermarket.model;

import java.util.LinkedHashMap;
import java.util.Map;

public class Cart {
    // Map<Product, quantity>
    private Map<Product, Integer> products = new LinkedHashMap<>();

    public Cart() {}

    public Map<Product, Integer> getProducts() {
        return products;
    }

    public void setProducts(Map<Product, Integer> products) {
        this.products = products;
    }

    // ✅ Thêm sản phẩm
    public void addProduct(Product product, int quantity) {
        int oldQty = products.getOrDefault(product, 0);
        products.put(product, oldQty + quantity);
    }

    // ✅ Cập nhật số lượng
    public void updateProduct(Product product, int quantity) {
        if (quantity <= 0) {
            products.remove(product);
        } else {
            products.put(product, quantity);
        }
    }

    // ✅ Xóa sản phẩm
    public void removeProduct(Product product) {
        products.remove(product);
    }

    // ✅ Xóa toàn bộ
    public void clear() {
        products.clear();
    }

    // ✅ Kiểm tra trống
    public boolean isEmpty() {
        return products.isEmpty();
    }

    // ✅ Tính tổng tiền
    public double getTotal() {
        double total = 0;
        for (Map.Entry<Product, Integer> entry : products.entrySet()) {
            total += entry.getKey().getUnitPrice() * entry.getValue();
        }
        return total;
    }
}
