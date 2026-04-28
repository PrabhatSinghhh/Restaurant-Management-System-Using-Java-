package com.restaurant.service;


import com.restaurant.model.Customer;
import com.restaurant.model.Order;
import com.restaurant.model.OrderItem;

import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.List;

public class BillService {

    private static final double TAX_RATE = 0.05;     // 5% tax
    private static final double DISCOUNT_RATE = 0.10; // 10% discount (optional)

    // 🔹 Generate full bill
    public static void generateBill(Customer customer, Order order) {

        if (order == null || order.isEmpty()) {
            System.out.println("No items in order. Cannot generate bill.");
            return;
        }

        printHeader();
        printCustomerDetails(customer);
        printOrderDetails(order);
        printSummary(order);
        printFooter();
    }

    // 🔹 Print Header
    private static void printHeader() {
        System.out.println("\n=====================================");
        System.out.println("        🍽️ RESTAURANT BILL           ");
        System.out.println("=====================================");

        SimpleDateFormat sdf = new SimpleDateFormat("dd-MM-yyyy HH:mm:ss");
        System.out.println("Date: " + sdf.format(new Date()));
    }

    // 🔹 Print Customer Details
    private static void printCustomerDetails(Customer customer) {
        System.out.println("\nCustomer Details:");
        if (customer != null) {
            System.out.println("Name  : " + customer.getName());
            System.out.println("Phone : " + customer.getPhone());
        } else {
            System.out.println("Guest Customer");
        }
    }

    // 🔹 Print Order Details
    private static void printOrderDetails(Order order) {
        System.out.println("\n-------------------------------------");
        System.out.println("Items:");
        System.out.println("-------------------------------------");

        List<OrderItem> items = order.getItems();

        for (OrderItem item : items) {
            System.out.println(item.getFormattedBillLine());
        }
    }

    // 🔹 Print Summary (Total, Tax, Discount)
    private static void printSummary(Order order) {
        double subtotal = order.calculateTotal();
        double tax = calculateTax(subtotal);
        double discount = calculateDiscount(subtotal);
        double grandTotal = subtotal + tax - discount;

        System.out.println("-------------------------------------");
        System.out.println("Subtotal      : ₹" + subtotal);
        System.out.println("Tax (5%)      : ₹" + tax);
        System.out.println("Discount (10%): ₹" + discount);
        System.out.println("-------------------------------------");
        System.out.println("Grand Total   : ₹" + grandTotal);
    }

    // 🔹 Calculate Tax
    private static double calculateTax(double amount) {
        return amount * TAX_RATE;
    }

    // 🔹 Calculate Discount
    private static double calculateDiscount(double amount) {
        if (amount > 500) { // apply discount only if bill > 500
            return amount * DISCOUNT_RATE;
        }
        return 0;
    }

    // 🔹 Print Footer
    private static void printFooter() {
        System.out.println("\n=====================================");
        System.out.println("   Thank you! Visit Again 🙏");
        System.out.println("=====================================");
    }

    // 🔹 Generate simple bill (without discount)
    public static void generateSimpleBill(Customer customer, Order order) {
        double total = order.calculateTotal();
        double tax = calculateTax(total);

        System.out.println("\n----- SIMPLE BILL -----");
        if (customer != null) {
            System.out.println("Customer: " + customer.getName());
        }

        for (OrderItem item : order.getItems()) {
            System.out.println(item.getFormattedBillLine());
        }

        System.out.println("Total : ₹" + total);
        System.out.println("Tax   : ₹" + tax);
        System.out.println("Final : ₹" + (total + tax));
    }

    // 🔹 Generate bill as String (for file saving / API)
    public static String generateBillAsString(Customer customer, Order order) {
        StringBuilder sb = new StringBuilder();

        sb.append("\n====== RESTAURANT BILL ======\n");

        if (customer != null) {
            sb.append("Customer: ").append(customer.getName()).append("\n");
        }

        for (OrderItem item : order.getItems()) {
            sb.append(item.getFormattedBillLine()).append("\n");
        }

        double total = order.calculateTotal();
        double tax = calculateTax(total);

        sb.append("-----------------------------\n");
        sb.append("Total: ₹").append(total).append("\n");
        sb.append("Tax  : ₹").append(tax).append("\n");
        sb.append("Final: ₹").append(total + tax).append("\n");

        return sb.toString();
    }
}
