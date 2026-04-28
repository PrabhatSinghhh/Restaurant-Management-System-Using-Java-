package com.restaurant.model;


public class MenuItem {

    private int id;
    private String name;
    private double price;

    // 🔹 Constructor
    public MenuItem(int id, String name, double price) {
        this.id = id;
        this.name = name;
        this.price = price;
    }

    // 🔹 Getter Methods
    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public double getPrice() {
        return price;
    }

    // 🔹 Setter Methods
    public void setId(int id) {
        this.id = id;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setPrice(double price) {
        this.price = price;
    }

    // 🔹 Display Method
    public void displayItem() {
        System.out.println(id + ". " + name + " - ₹" + price);
    }

    // 🔹 toString (useful for debugging/logs)
    @Override
    public String toString() {
        return "MenuItem{" +
                "id=" + id +
                ", name='" + name + '\'' +
                ", price=" + price +
                '}';
    }
}
