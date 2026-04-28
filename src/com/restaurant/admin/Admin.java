package com.restaurant.admin;

import java.util.Scanner;
import com.restaurant.model.MenuItem;
import com.restaurant.service.MenuService;

public class Admin {

    private static final String USERNAME = "admin";
    private static final String PASSWORD = "1234";

    // 🔐 Login Method
    public static boolean login(Scanner sc) {
        System.out.print("Enter Admin Username: ");
        String user = sc.next();

        System.out.print("Enter Password: ");
        String pass = sc.next();

        if (user.equals(USERNAME) && pass.equals(PASSWORD)) {
            System.out.println("✅ Login Successful!");
            return true;
        } else {
            System.out.println("❌ Invalid Credentials!");
            return false;
        }
    }

    // ⚙️ Admin Panel
    public static void adminPanel(Scanner sc, MenuService menuService) {

        if (!login(sc)) {
            return;
        }

        while (true) {
            System.out.println("\n====== ADMIN PANEL ======");
            System.out.println("1. View Menu");
            System.out.println("2. Add Item");
            System.out.println("3. Remove Item");
            System.out.println("4. Update Item");
            System.out.println("5. Logout");

            System.out.print("Enter choice: ");
            int choice = sc.nextInt();

            switch (choice) {

                case 1:
                    menuService.displayMenu();
                    break;

                case 2:
                    addItem(sc, menuService);
                    break;

                case 3:
                    removeItem(sc, menuService);
                    break;

                case 4:
                    updateItem(sc, menuService);
                    break;

                case 5:
                    System.out.println("Logging out...");
                    return;

                default:
                    System.out.println("Invalid choice!");
            }
        }
    }

    // ➕ Add Item
    private static void addItem(Scanner sc, MenuService menuService) {
        System.out.print("Enter Item ID: ");
        int id = sc.nextInt();
        sc.nextLine(); // clear buffer

        System.out.print("Enter Item Name: ");
        String name = sc.nextLine();

        System.out.print("Enter Price: ");
        double price = sc.nextDouble();

        MenuItem item = new MenuItem(id, name, price);
        menuService.addItem(item);

        System.out.println("✅ Item added successfully!");
    }

    // ❌ Remove Item
    private static void removeItem(Scanner sc, MenuService menuService) {
        System.out.print("Enter Item ID to remove: ");
        int id = sc.nextInt();

        boolean removed = menuService.removeItem(id);

        if (removed) {
            System.out.println("✅ Item removed successfully!");
        } else {
            System.out.println("❌ Item not found!");
        }
    }

    // ✏️ Update Item
    private static void updateItem(Scanner sc, MenuService menuService) {
        System.out.print("Enter Item ID to update: ");
        int id = sc.nextInt();
        sc.nextLine();

        System.out.print("Enter New Name: ");
        String newName = sc.nextLine();

        System.out.print("Enter New Price: ");
        double newPrice = sc.nextDouble();

        boolean updated = menuService.updateItem(id, newName, newPrice);

        if (updated) {
            System.out.println("✅ Item updated successfully!");
        } else {
            System.out.println("❌ Item not found!");
        }
    }
}

