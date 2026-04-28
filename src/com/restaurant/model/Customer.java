package com.restaurant.model;

public class Customer {

    private String name;
    private String phone;

    // 🔹 Constructor
    public Customer(String name, String phone) {
        this.name = name;
        this.phone = phone;
    }

    // 🔹 Getter Methods
    public String getName() {
        return name;
    }

    public String getPhone() {
        return phone;
    }

    // 🔹 Setter Methods
    public void setName(String name) {
        this.name = name;
    }

    public void setPhone(String phone) {
        this.phone = phone;
    }

    // 🔹 Display Method
    public void displayCustomer() {
        System.out.println("Customer Name: " + name);
        System.out.println("Phone Number: " + phone);
    }
}
