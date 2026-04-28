package com.restaurant.model;


public class OrderItem {

    private MenuItem item;     // reference to menu item
    private int quantity;

    // 🔹 Constructor
    public OrderItem(MenuItem item, int quantity) {
        this.item = item;
        this.quantity = quantity;
    }

    // 🔹 Getter Methods
    public MenuItem getItem() {
        return item;
    }

    public int getQuantity() {
        return quantity;
    }

    // 🔹 Setter Methods
    public void setItem(MenuItem item) {
        this.item = item;
    }

    public void setQuantity(int quantity) {
        if (quantity > 0) {
            this.quantity = quantity;
        } else {
            System.out.println("Invalid quantity!");
        }
    }

    // 🔹 Increase quantity
    public void increaseQuantity(int amount) {
        if (amount > 0) {
            this.quantity += amount;
        } else {
            System.out.println("Invalid increment value!");
        }
    }

    // 🔹 Decrease quantity
    public void decreaseQuantity(int amount) {
        if (amount > 0 && this.quantity - amount >= 0) {
            this.quantity -= amount;
        } else {
            System.out.println("Invalid decrement value!");
        }
    }

    // 🔹 Calculate total price
    public double getTotalPrice() {
        if (item == null) {
            return 0;
        }
        return item.getPrice() * quantity;
    }

    // 🔹 Display item details
    public void display() {
        if (item != null) {
            System.out.println(item.getName() +
                    " | Price: ₹" + item.getPrice() +
                    " | Qty: " + quantity +
                    " | Total: ₹" + getTotalPrice());
        } else {
            System.out.println("Invalid item!");
        }
    }

    // 🔹 Apply discount (optional feature)
    public double applyDiscount(double discountPercent) {
        if (discountPercent < 0 || discountPercent > 100) {
            System.out.println("Invalid discount!");
            return getTotalPrice();
        }

        double total = getTotalPrice();
        double discount = total * (discountPercent / 100);
        return total - discount;
    }

    // 🔹 Check if same item
    public boolean isSameItem(int itemId) {
        if (item == null) return false;
        return item.getId() == itemId;
    }

    // 🔹 Reset item
    public void resetItem() {
        this.item = null;
        this.quantity = 0;
    }

    // 🔹 Validate item
    public boolean isValid() {
        return item != null && quantity > 0;
    }

    // 🔹 Override toString
    @Override
    public String toString() {
        return "OrderItem{" +
                "item=" + (item != null ? item.getName() : "null") +
                ", price=" + (item != null ? item.getPrice() : 0) +
                ", quantity=" + quantity +
                ", total=" + getTotalPrice() +
                '}';
    }

    // 🔹 Clone object (advanced)
    public OrderItem cloneItem() {
        return new OrderItem(this.item, this.quantity);
    }

    // 🔹 Compare two items
    public boolean equals(OrderItem other) {
        if (other == null) return false;
        if (this.item == null || other.item == null) return false;
        return this.item.getId() == other.item.getId();
    }

    // 🔹 Print formatted line (for bill)
    public String getFormattedBillLine() {
        if (item == null) return "";
        return item.getName() + " x " + quantity + " = ₹" + getTotalPrice();
    }
}
