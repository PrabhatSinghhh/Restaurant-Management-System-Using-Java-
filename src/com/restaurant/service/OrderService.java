package com.restaurant.service;


import com.restaurant.model.MenuItem;
import com.restaurant.model.Order;
import com.restaurant.model.OrderItem;

import java.util.List;

public class OrderService {

    private Order currentOrder;

    // 🔹 Constructor
    public OrderService() {
        currentOrder = new Order();
    }

    // 🔹 Start new order
    public void createNewOrder() {
        currentOrder = new Order();
        System.out.println("🆕 New order created!");
    }

    // 🔹 Add item to order
    public void addItemToOrder(MenuItem item, int quantity) {
        if (item == null) {
            System.out.println("❌ Invalid item!");
            return;
        }

        if (quantity <= 0) {
            System.out.println("❌ Quantity must be greater than 0!");
            return;
        }

        currentOrder.addItem(item, quantity);
    }

    // 🔹 Remove item from order
    public void removeItemFromOrder(int itemId) {
        boolean removed = currentOrder.removeItem(itemId);

        if (!removed) {
            System.out.println("❌ Item not found in order!");
        }
    }

    // 🔹 Update item quantity
    public void updateItemQuantity(int itemId, int newQuantity) {
        List<OrderItem> items = currentOrder.getItems();

        for (OrderItem orderItem : items) {
            if (orderItem.getItem().getId() == itemId) {

                if (newQuantity <= 0) {
                    currentOrder.removeItem(itemId);
                    System.out.println("Item removed due to zero quantity.");
                } else {
                    orderItem.setQuantity(newQuantity);
                    System.out.println("Quantity updated!");
                }
                return;
            }
        }

        System.out.println("❌ Item not found!");
    }

    // 🔹 View current order
    public void viewOrder() {
        if (currentOrder.isEmpty()) {
            System.out.println("🛒 Order is empty!");
        } else {
            currentOrder.displayOrder();
        }
    }

    // 🔹 Get total amount
    public double getTotalAmount() {
        return currentOrder.calculateTotal();
    }

    // 🔹 Clear order
    public void clearOrder() {
        currentOrder.clearOrder();
    }

    // 🔹 Checkout (final step)
    public void checkout() {
        if (currentOrder.isEmpty()) {
            System.out.println("❌ Cannot checkout. Order is empty!");
            return;
        }

        System.out.println("\n✅ Checkout successful!");
        currentOrder.displayOrder();
        System.out.println("Total Payable: ₹" + getTotalAmount());

        // reset order after checkout
        createNewOrder();
    }

    // 🔹 Get current order object
    public Order getCurrentOrder() {
        return currentOrder;
    }

    // 🔹 Apply discount on total (optional feature)
    public double applyDiscount(double percent) {
        if (percent < 0 || percent > 100) {
            System.out.println("❌ Invalid discount percentage!");
            return getTotalAmount();
        }

        double total = getTotalAmount();
        double discount = total * (percent / 100);

        return total - discount;
    }

    // 🔹 Print short summary
    public void printSummary() {
        System.out.println("\n------ ORDER SUMMARY ------");

        if (currentOrder.isEmpty()) {
            System.out.println("No items added.");
            return;
        }

        for (OrderItem item : currentOrder.getItems()) {
            System.out.println(item.getFormattedBillLine());
        }

        System.out.println("---------------------------");
        System.out.println("Total: ₹" + getTotalAmount());
    }

    // 🔹 Check if order has items
    public boolean hasItems() {
        return !currentOrder.isEmpty();
    }
}
