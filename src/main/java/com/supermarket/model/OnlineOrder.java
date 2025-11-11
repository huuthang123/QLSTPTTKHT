package com.supermarket.model;

import java.util.ArrayList;
import java.util.List;

public class OnlineOrder {
    private int id;
    private String orderDate;
    private String status;
    private Integer wareHouseStaffId;
    private Integer deliveryStaffId;
    private int customerId;
    private List<OrderProduct> products = new ArrayList<>();

    public OnlineOrder() {}

    public OnlineOrder(int id, String orderDate, String status, int customerId) {
        this.id = id;
        this.orderDate = orderDate;
        this.status = status;
        this.customerId = customerId;
    }

    // ✅ Getters & Setters
    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public String getOrderDate() { return orderDate; }
    public void setOrderDate(String orderDate) { this.orderDate = orderDate; }

    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }

    public Integer getWareHouseStaffId() { return wareHouseStaffId; }
    public void setWareHouseStaffId(Integer wareHouseStaffId) { this.wareHouseStaffId = wareHouseStaffId; }

    public Integer getDeliveryStaffId() { return deliveryStaffId; }
    public void setDeliveryStaffId(Integer deliveryStaffId) { this.deliveryStaffId = deliveryStaffId; }

    public int getCustomerId() { return customerId; }
    public void setCustomerId(int customerId) { this.customerId = customerId; }

    public List<OrderProduct> getProducts() { return products; }
    public void setProducts(List<OrderProduct> products) { this.products = products; }

    // ✅ Thêm sản phẩm vào danh sách đơn hàng
    public void addProduct(Product product, int quantity, double price) {
        OrderProduct op = new OrderProduct(product, quantity, price);
        products.add(op);
    }

    // ✅ Tính tổng tiền đơn hàng
    public double getTotal() {
        return products.stream()
                       .mapToDouble(OrderProduct::getSubtotal)
                       .sum();
    }

    // ✅ Kiểm tra trạng thái đơn hàng
    public boolean isPending() {
        return "Pending".equalsIgnoreCase(status);
    }
}
