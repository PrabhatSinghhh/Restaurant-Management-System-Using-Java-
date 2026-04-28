package com.restaurant;

import com.restaurant.admin.Admin;
import com.restaurant.model.Customer;
import com.restaurant.model.MenuItem;
import com.restaurant.service.BillService;
import com.restaurant.service.MenuService;
import com.restaurant.service.OrderService;
import com.restaurant.util.InputHelper;

public class Main {

    public static void main(String[] args) {

        MenuService menuService = new MenuService();
        OrderService orderService = new OrderService();

        while (true) {
            System.out.println("\n====== RESTAURANT MANAGEMENT SYSTEM ======");
            System.out.println("1. Customer");
            System.out.println("2. Admin");
            System.out.println("3. Exit");

            int choice = InputHelper.readChoice("Enter choice: ", 1, 3);

            switch (choice) {
                case 1:
                    handleCustomer(menuService, orderService);
                    break;

                case 2:
                    Admin.adminPanel(new java.util.Scanner(System.in), menuService);
                    break;

                case 3:
                    System.out.println("🙏 Thank you! Visit again.");
                    System.exit(0);
            }
        }
    }

    // ---------------- CUSTOMER FLOW ----------------
    private static void handleCustomer(MenuService menuService, OrderService orderService) {

        System.out.println("\n------ CUSTOMER SECTION ------");

        String name = InputHelper.readNonEmptyString("Enter Name: ");
        String phone = InputHelper.readPhone("Enter Phone: ");

        Customer customer = new Customer(name, phone);
        orderService.createNewOrder();

        while (true) {
            System.out.println("\n1. View Menu");
            System.out.println("2. Add Item");
            System.out.println("3. Remove Item");
            System.out.println("4. View Order");
            System.out.println("5. Checkout");
            System.out.println("6. Cancel Order");

            int choice = InputHelper.readChoice("Enter choice: ", 1, 6);

            switch (choice) {

                case 1:
                    menuService.displayMenu();
                    break;

                case 2:
                    menuService.displayMenu();
                    int id = InputHelper.readInt("Enter Item ID: ");
                    int qty = InputHelper.readPositiveInt("Enter Quantity: ");

                    MenuItem item = menuService.getItemById(id);

                    if (item != null) {
                        orderService.addItemToOrder(item, qty);
                    } else {
                        System.out.println("❌ Invalid Item ID!");
                    }
                    break;

                case 3:
                    int removeId = InputHelper.readInt("Enter Item ID to remove: ");
                    orderService.removeItemFromOrder(removeId);
                    break;

                case 4:
                    orderService.viewOrder();
                    break;

                case 5:
                    if (!orderService.hasItems()) {
                        System.out.println("❌ Order is empty!");
                        break;
                    }

                    // generate bill
                    BillService.generateBill(customer, orderService.getCurrentOrder());

                    System.out.println("✅ Order placed successfully!");
                    return;

                case 6:
                    boolean confirm = InputHelper.confirm("Are you sure you want to cancel order?");
                    if (confirm) {
                        orderService.clearOrder();
                        System.out.println("❌ Order cancelled!");
                        return;
                    }
                    break;
            }
        }
    }
}