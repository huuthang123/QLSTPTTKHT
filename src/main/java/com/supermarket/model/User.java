package com.supermarket.model;

import java.time.LocalDate;

public class User {
    private int id;
    private String fullName;
    private String username;
    private String email;
    private String password;
    private String role;         // Manager, Warehouse, Cashier, Delivery, Customer

    // Các trường tùy chọn (phù hợp bảng tblCustomer/tblStaff)
    private String phoneNumber;
    private String address;
    private LocalDate dob;       // có thể null với staff
    private Boolean isMember;    // chỉ với customer

    public User() {}

    public User(int id, String fullName, String username, String email, String password, String role) {
        this.id = id; this.fullName = fullName; this.username = username;
        this.email = email; this.password = password; this.role = role;
    }

    // Getters & Setters
    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public String getFullName() { return fullName; }
    public void setFullName(String fullName) { this.fullName = fullName; }

    public String getUsername() { return username; }
    public void setUsername(String username) { this.username = username; }

    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }

    public String getPassword() { return password; }
    public void setPassword(String password) { this.password = password; }

    public String getRole() { return role; }
    public void setRole(String role) { this.role = role; }

    public String getPhoneNumber() { return phoneNumber; }
    public void setPhoneNumber(String phoneNumber) { this.phoneNumber = phoneNumber; }

    public String getAddress() { return address; }
    public void setAddress(String address) { this.address = address; }

    public LocalDate getDob() { return dob; }
    public void setDob(LocalDate dob) { this.dob = dob; }

    public Boolean getIsMember() { return isMember; }
    public void setIsMember(Boolean isMember) { this.isMember = isMember; }
}
