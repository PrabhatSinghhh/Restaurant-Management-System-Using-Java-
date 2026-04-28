package com.restaurant.model;


import java.util.ArrayList;
import java.util.List;

public class Order {

    private List<OrderItem> items;   // list of ordered items
    private int orderId;
    private static int counter = 1;

    // 🔹 Constructor
    public Order() {
        this.items = new ArrayList<>();
        this.orderId = counter++;
    }

    // 🔹 Add item to order
    public void addItem(MenuItem item, int quantity) {
        if (item == null || quantity <= 0) {
            System.out.println("Invalid item or quantity!");
            return;
        }

        // check if item already exists → update quantity
        for (OrderItem orderItem : items) {
            if (orderItem.getItem().getId() == item.getId()) {
                orderItem.setQuantity(orderItem.getQuantity() + quantity);
                System.out.println("Quantity updated!");
                return;
            }
        }

        // otherwise add new item
        items.add(new OrderItem(item, quantity));
        System.out.println("Item added to order!");
    }

    // 🔹 Remove item from order
    public boolean removeItem(int itemId) {
        for (OrderItem orderItem : items) {
            if (orderItem.getItem().getId() == itemId) {
                items.remove(orderItem);
                System.out.println("Item removed!");
                return true;
            }
        }
        System.out.println("Item not found!");
        return false;
    }

    // 🔹 Calculate total bill
    public double calculateTotal() {
        double total = 0;
        for (OrderItem orderItem : items) {
            total += orderItem.getTotalPrice();
        }
        return total;
    }

    // 🔹 Display order details
    public void displayOrder() {
        System.out.println("\n====== ORDER DETAILS ======");
        System.out.println("Order ID: " + orderId);

        if (items.isEmpty()) {
            System.out.println("No items in order!");
            return;
        }

        for (OrderItem orderItem : items) {
            orderItem.display();
        }

        System.out.println("---------------------------");
        System.out.println("Total Amount: ₹" + calculateTotal());
    }

    // 🔹 Check if order is empty
    public boolean isEmpty() {
        return items.isEmpty();
    }

    // 🔹 Clear order
    public void clearOrder() {
        items.clear();
        System.out.println("Order cleared!");
    }

    // 🔹 Getter methods
    public List<OrderItem> getItems() {
        return items;
    }

    public int getOrderId() {
        return orderId;
    }
}
